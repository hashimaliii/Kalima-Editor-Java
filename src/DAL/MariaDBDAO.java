package DAL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DTO.FileDTO;

public class MariaDBDAO implements iMariaDBDAO {

	String URL = "jdbc:mariadb://localhost:3306/kalimaeditor";
	String USERNAME = "root";
	String PASSWORD = "12345678";

	@Override
	public boolean createFileIntoMariaDB(String nameOfFile, String hash, String content) {

		String query = "INSERT INTO files (name, hash, content) VALUES (?, ?, ?)";
	    
	    try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); PreparedStatement stmt = conn.prepareStatement(query)) {
	         
	        stmt.setString(1, nameOfFile);  // Set the name of the file
	        stmt.setString(2, hash);		// Set the hash of the file content
	        stmt.setString(3, content);     // Set the content of the file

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
	public boolean updateFileIntoMariaDB(int id, String nameOfFile, String hash , String content) {

	    String query = "UPDATE files SET content = ?, hash = ?, name = ? WHERE id = ?";

	    try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); PreparedStatement stmt = conn.prepareStatement(query)) {
	        
	        stmt.setString(1, content);      // Set the updated content
	        stmt.setString(2, hash);		// Set the updated hash
	        stmt.setString(3, nameOfFile);   // Set the file name to update the content for
	        stmt.setInt(4, id);   // Set the id to update the content for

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

	    try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); PreparedStatement stmt = conn.prepareStatement(query)) {
	         
	        stmt.setInt(1, id);  // Set the id for deletion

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

	    try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); PreparedStatement stmt = conn.prepareStatement(query)) {
	         
			ResultSet rs = stmt.executeQuery();
			while (rs.next())
			{
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String hash = rs.getString("hash");
				String content = rs.getString("content");
				files.add(new FileDTO(id, name, hash, content));
			}
			
			return files;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

}
