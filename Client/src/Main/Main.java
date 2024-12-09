package Main;

import java.io.FileInputStream;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Properties;

import Common.iBO;
import Common.iPLFacade;
import Common.iViewGUIPO;
import PL.PLFacade;
import PL.ViewGUIPO;

public class Main {

	public static void main(String[] args) {
		try {
			
			String configFilePath = "config.properties";
			FileInputStream propsInput = new FileInputStream(configFilePath);
			Properties prop = new Properties();
			prop.load(propsInput);

			int rmiPort = Integer.parseInt(prop.getProperty("RMI.PORT"));
			String host = prop.getProperty("RMI.HOST");
			Registry registry = LocateRegistry.getRegistry(host, rmiPort);
			iBO bo = (iBO) registry.lookup("BO");

			// Presentation Layer Objects
			iViewGUIPO viewGUIPO = new ViewGUIPO(bo);
			iPLFacade plFacade = new PLFacade(viewGUIPO);
			
			bo.registerClient(plFacade);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
