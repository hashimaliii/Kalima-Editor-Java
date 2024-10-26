package DAL;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import DTO.FileDTO;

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
		try {
			hash = TextHashCalculator.calculateHash(content);

			List<FileDTO> files = getFilesFromMariaDB();

			for (FileDTO file : files) {
				if (file.getHash().contentEquals(hash)) {
					return false;
				}
			}
		} catch (Exception e) {
			return false;
//			e.printStackTrace();
		}

		String query = "INSERT INTO files (name, hash, content) VALUES (?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, nameOfFile); // Set the name of the file
			stmt.setString(2, hash); // Set the hash of the file content
			stmt.setString(3, content); // Set the content of the file

			int rowsInserted = stmt.executeUpdate();
			if (rowsInserted > 0) {
//	            System.out.println("File successfully inserted into the database.");
				return true;
			} else {
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean updateFileIntoMariaDB(int id, String nameOfFile, String content) {

//	    String query = "UPDATE files SET content = ?, hash = ?, name = ? WHERE id = ?";
		String query = "UPDATE files SET content = ?, name = ? WHERE id = ?";

		try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, content); // Set the updated content
//	        stmt.setString(2, hash);		// Set the updated hash
			stmt.setString(2, nameOfFile); // Set the file name to update the content for
			stmt.setInt(3, id); // Set the id to update the content for

			int rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
//	            System.out.println("File content successfully updated in the database.");
				return true;
			} else {
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean deleteFileFromMariaDB(int id) {

		String query = "DELETE FROM files WHERE id = ?";

		try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, id); // Set the id for deletion

			int rowsDeleted = stmt.executeUpdate();
			if (rowsDeleted > 0) {
//	            System.out.println("File successfully deleted from the database.");
				return true;
			} else {
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<FileDTO> getFilesFromMariaDB() {

		List<FileDTO> files = new ArrayList<>();
		String query = "SELECT * FROM files";

		try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String content = rs.getString("content");
				String hash = rs.getString("hash");
				String created_date = rs.getString("created_date");
				String modified_date = rs.getString("modified_date");
				files.add(new FileDTO(id, name, content, hash, created_date, modified_date));
			}

			return files;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public FileDTO getFileFromMariaDB(int inpID) {
		String query = "SELECT * FROM files where id = ?";

		try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, inpID);
			ResultSet rs = stmt.executeQuery();
			rs.next();

			int id = rs.getInt("id");
			String name = rs.getString("name");
			String content = rs.getString("content");
			String hash = rs.getString("hash");
			String created_date = rs.getString("created_date");
			String modified_date = rs.getString("modified_date");

			return new FileDTO(id, name, content, hash, created_date, modified_date);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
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
