package DAL;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import BLL.KalimaEditorBO;

public class MariaDBConnection {
	private static final Logger logger = LogManager.getLogger(KalimaEditorBO.class);
	static String URL = "";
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

			URL = prop.getProperty("DATABASE.URL");
			URL += prop.getProperty("DATABASE.NAME");
			USERNAME = prop.getProperty("DATABASE.USERNAME");
			PASSWORD = prop.getProperty("DATABASE.PASSWORD");
			
		} catch (FileNotFoundException e) {
			logger.error(e.getMessage());
		} catch (IOException e) {
			logger.error(e.getMessage());
		}
	}
	
	public static Connection getConnection() {
		try {
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			return connection;
		} catch (SQLException e) {
			logger.error(e.getMessage());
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
			logger.error(e.getMessage());
		}
		return false;
	}
}