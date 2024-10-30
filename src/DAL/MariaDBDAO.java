package DAL;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import DTO.FileDTO;
import DTO.PageDTO;
import DTO.TransliteratedPageDTO;

public class MariaDBDAO implements iMariaDBDAO {

	String URL = "jdbc:mariadb://localhost:3306/kalimaeditor";
	String USERNAME = "";
	String PASSWORD = "";

	public MariaDBDAO() {
		try {
			String configFilePath = "config.properties";
			FileInputStream propsInput = new FileInputStream(configFilePath);
			Properties prop = new Properties();
			prop.load(propsInput);

			USERNAME = prop.getProperty("DATABASE.USERNAME");
			PASSWORD = prop.getProperty("DATABASE.PASSWORD");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean createFileIntoMariaDB(String nameOfFile, String content) {

		String hash;
		List<PageDTO> pages = new ArrayList<>();
		
		try {
			
			if (content.contentEquals("") || content == null)
			{
				hash = TextHashCalculator.calculateHash(nameOfFile);
			}
			else
			{
				hash = TextHashCalculator.calculateHash(content);
			}

			List<FileDTO> files = getFilesFromMariaDB();

			for (FileDTO file : files) {
				if (file.getHash().contentEquals(hash)) {
					return false;
				}
			}
			
			pages = Pagination.paginateText(content);
			
		} catch (Exception e) {
			return false;
//			e.printStackTrace();
		}

		
		String query = "";
		PreparedStatement stmt = null;
		int rowsInserted = 0;
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			conn.setAutoCommit(false);
			
			// Creating File in DB
			query = "INSERT INTO files (name, hash) VALUES (?, ?)";
			stmt = conn.prepareStatement(query);
			stmt.setString(1, nameOfFile); // Set the name of the file
			stmt.setString(2, hash); // Set the hash of the file content

			rowsInserted = stmt.executeUpdate();
			if (rowsInserted > 0) {
//	            System.out.println("File successfully inserted into the database.");
//				return true;
			} else {
				throw new Exception("file row not inserted");
			}

			query = "SELECT id from files WHERE hash = ?";
			stmt = conn.prepareStatement(query);
			stmt.setString(1, hash);
			ResultSet rs = stmt.executeQuery();
			rs.next();
			int id = rs.getInt("id");

			for (int i = 0; i < pages.size(); i++)
			{
				// Creating Pages in DB
				query = "INSERT INTO pages (file_id, page_number, content) VALUES (?, ?, ?)";
				stmt = conn.prepareStatement(query);
				stmt.setInt(1, id); // Set the name of the file
				stmt.setInt(2, pages.get(i).getPage_number()); // Set the page_number of the file page
				stmt.setString(3 , pages.get(i).getContent()); // Set the content of the file pages

				rowsInserted = stmt.executeUpdate();

				if (rowsInserted > 0) {
//		            System.out.println("File successfully inserted into the database.");
//					return true;
				} else {
					throw new Exception("pages row not inserted");
				}
				
				query = "SELECT id from pages WHERE file_id = ? AND page_number = ?";
				stmt = conn.prepareStatement(query);
				stmt.setInt(1, id);
				stmt.setInt(2, pages.get(i).getPage_number()); // Set the page_number of the file page
				ResultSet rsPages = stmt.executeQuery();
				rsPages.next();
				int page_id = rsPages.getInt("id");
				
				String transliterationOfPage = Transliteration.transliterate(pages.get(i).getContent());
				
				// Creating Pages in DB
				query = "INSERT INTO transliterated_pages (page_id, content) VALUES (?, ?)";
				stmt = conn.prepareStatement(query);
				stmt.setInt(1, page_id); // Set the name of the file
				stmt.setString(2, transliterationOfPage); // Set the content of the file pages transliterated

				rowsInserted = stmt.executeUpdate();

				if (rowsInserted > 0) {
//		            System.out.println("File successfully inserted into the database.");
//					return true;
				} else {
					throw new Exception("transliterated row not inserted");
				}
			}
			
			conn.commit();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			try {
				conn.rollback();
				conn.close();
			} catch (SQLException e1) {
				e.printStackTrace();
			}
			return false;
		}
	}

	@Override
	public boolean updateFilePageIntoMariaDB(int file_id, int page_number, String nameOfFile, String content) {

		String query = "";
		PreparedStatement stmt = null;
		int rowsUpdated = 0;
		Connection conn = null;
		
		try {
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			conn.setAutoCommit(false);
	//	    String query = "UPDATE files SET content = ?, hash = ?, name = ? WHERE id = ?";
			query = "UPDATE files SET name = ?, modified_date = CURRENT_TIMESTAMP() WHERE id = ?";
			stmt = conn.prepareStatement(query);

			stmt.setString(1, nameOfFile); // Set the file name to update the content for
//	        stmt.setString(2, hash);		// Set the updated hash
			stmt.setInt(2, file_id); // Set the id to update the content for

			rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
//	            System.out.println("File content successfully updated in the database.");
				
			} else {
				throw new Exception("file row not updated");
			}
			
			query = "UPDATE pages SET content = ? WHERE page_number = ? AND file_id = ?";
			stmt = conn.prepareStatement(query);

			stmt.setString(1, content); // Set the file name to update the content for
//	        stmt.setString(2, hash);		// Set the updated hash
			stmt.setInt(2, page_number); // Set the page_id to update the content for
			stmt.setInt(3, file_id); // Set the file_id to update the content for

			rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
//	            System.out.println("File content successfully updated in the database.");
				
			} else {
				throw new Exception("page row not updated");
			}
			
			query = "SELECT id from pages WHERE file_id = ? AND page_number = ?";
			stmt = conn.prepareStatement(query);
			stmt.setInt(1, file_id);
			stmt.setInt(2, page_number); // Set the page_number of the file page
			ResultSet rsPages = stmt.executeQuery();
			rsPages.next();
			int page_id = rsPages.getInt("id");
			
			query = "UPDATE transliterated_pages SET content = ? WHERE page_id = ?";
			stmt = conn.prepareStatement(query);

			String transliterationOfPage = Transliteration.transliterate(content);
			stmt.setString(1, transliterationOfPage); // Set the file name to update the content for
//	        stmt.setString(2, hash);		// Set the updated hash
			stmt.setInt(2, page_id); // Set the page_id to update the content for

			rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
//	            System.out.println("File content successfully updated in the database.");
				
			} else {
				throw new Exception("transliterated page row not updated");
			}
			
			conn.commit();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			try {
				conn.rollback();
				conn.close();
			} catch (SQLException e1) {
				e.printStackTrace();
			}
			return false;
		}
	}

	@Override
	public boolean deleteFileFromMariaDB(int id) {

		String query = "DELETE FROM files WHERE id = ?";
		PreparedStatement stmt = null;
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			stmt = conn.prepareStatement(query);
			stmt.setInt(1, id); // Set the id for deletion

			int rowsDeleted = stmt.executeUpdate();
			if (rowsDeleted > 0) {
//	            System.out.println("File successfully deleted from the database.");
				
			} else {
				throw new Exception("row not deleted");
			}

			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			try {
				conn.close();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			return false;
		}
	}

	@Override
	public List<FileDTO> getFilesFromMariaDB() {

		Connection conn = null;
		try {
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			List<FileDTO> files = new ArrayList<>();
	
			String query = "SELECT * FROM files";
			PreparedStatement stmt = conn.prepareStatement(query);
		
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String hash = rs.getString("hash");
				String created_date = rs.getString("created_date");
				String modified_date = rs.getString("modified_date");
				
				List<PageDTO> pages = new ArrayList<>();
				
				query = "SELECT * FROM pages WHERE file_id = ?";
				stmt = conn.prepareStatement(query);
				stmt.setInt(1, id); // File id
				ResultSet rsPages = stmt.executeQuery();
				
				while (rsPages.next()) {
					int page_id = rsPages.getInt("id");
					int page_number = rsPages.getInt("page_number");
					String content = rsPages.getString("content");
					TransliteratedPageDTO tPage = null;
					
					query = "SELECT * FROM transliterated_pages WHERE page_id = ?";
					stmt = conn.prepareStatement(query);
					stmt.setInt(1, page_id); // File id
					ResultSet rsTPages = stmt.executeQuery();
					
					if (rsTPages.next()) {
						int tpage_id = rsTPages.getInt("id");
						String tContent = rsTPages.getString("content");
						pages.add(new PageDTO(page_id, id, page_number, content, new TransliteratedPageDTO(tpage_id, page_id, tContent)));
					}
					else {
						pages.add(new PageDTO(page_id, id, page_number, content, null));
					}
				}
				
				files.add(new FileDTO(id, name, pages, hash, created_date, modified_date));
			}

			conn.close();
			return files;

		} catch (Exception e) {
			e.printStackTrace();
			try {
				conn.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			return null;
		}
	}

	@Override
	public FileDTO getFileFromMariaDB(int inpID) {

		try {
			List<FileDTO> files = this.getFilesFromMariaDB();
			
			for (int i = 0; i < files.size(); i++) {
				if (files.get(i).getId() == inpID) {
					return files.get(i);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean importFilesIntoMariaDB() {

		List<FileDTO> files = BrowseFiles.browseFiles();

		for (FileDTO file : files) {

			String nameOfFile = file.getName();
			String content = file.getContent();
			
			boolean result = createFileIntoMariaDB(nameOfFile, content);

			if (result == false) {
				return false;
			}
		}
		return true;
	}
}
