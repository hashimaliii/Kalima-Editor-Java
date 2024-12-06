package DAL;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import BLL.KalimaEditorBO;

public abstract class AbstractDAOFactory implements iDAOFactory {
	private static final Logger logger = LogManager.getLogger(KalimaEditorBO.class);
	private static iDAOFactory instance = null;

	public static final iDAOFactory getInstance() {
		if (instance == null) {
			String factoryClassName = null;
			try (FileInputStream input = new FileInputStream("config.properties"))
			{
				Properties prop = new Properties();
				prop.load(input);
				factoryClassName = prop.getProperty("DATABASE.TYPE");

				Class<?> clazz = Class.forName(factoryClassName); // Load class by

				instance = (iDAOFactory) clazz.getDeclaredConstructor().newInstance(); // Instantiate class

			} catch (IOException e) {
				logger.error(e.getMessage());
			} catch (Exception e) {
				logger.error(e.getMessage());
			}
		}
		return instance;
	}
}