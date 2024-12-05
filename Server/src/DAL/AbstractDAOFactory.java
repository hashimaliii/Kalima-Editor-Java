package DAL;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public abstract class AbstractDAOFactory implements iDAOFactory {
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
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return instance;
	}
}