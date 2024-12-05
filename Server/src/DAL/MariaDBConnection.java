package DAL;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MariaDBConnection {
	static String URL = "jdbc:mariadb://localhost:3306/";
	static String USERNAME = "";
	static String PASSWORD = "";
	static Connection connection;
	
	private MariaDBConnection() {
		
	}
	
	public static void setupMariaDBConnection() {
		try {
			String configFilePath = "config.properties";
			FileInputStream propsInput = new FileInputStream(configFilePath);
			Properties prop = new Properties();
			prop.load(propsInput);

			URL += prop.getProperty("DATABASE.NAME");
			USERNAME = prop.getProperty("DATABASE.USERNAME");
			PASSWORD = prop.getProperty("DATABASE.PASSWORD");
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() {
		try {
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			return connection;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static boolean closeConnection() {
		try {
			if(connection != null) {
				connection.close();
				return true; 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}