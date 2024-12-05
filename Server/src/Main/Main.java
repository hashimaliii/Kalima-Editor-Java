package Main;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Properties;

import BLL.BO;
import BLL.KalimaEditorBO;
import Common.iBO;
import Common.iKalimaEditorBO;
import DAL.AbstractDAOFactory;
import DAL.DAOFacade;
import DAL.iDAO;
import DAL.iDAOFacade;

public class Main {

	public static void main(String[] args) {

		try {
			// Data Access Layer Objects
			iDAO dao = AbstractDAOFactory.getInstance().createDAO();
			iDAOFacade daoFacade = new DAOFacade(dao);

			// Business Logic Layer Objects
			iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(daoFacade);
			iBO bo = new BO(kalimaEditorBO);

			String configFilePath = "config.properties";
			FileInputStream propsInput = new FileInputStream(configFilePath);
			Properties prop = new Properties();
			prop.load(propsInput);

			int rmiPort = Integer.parseInt(prop.getProperty("RMI.PORT"));
			Registry registry = LocateRegistry.createRegistry(rmiPort);
			registry.rebind("BO", bo);
			System.out.println("Server is live");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
