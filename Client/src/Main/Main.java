package Main;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import Common.iBO;
import Common.iPLFacade;
import Common.iViewGUIPO;
import PL.PLFacade;
import PL.ViewGUIPO;

public class Main {

	public static void main(String[] args) {
		try {
			Registry registry = LocateRegistry.getRegistry("localhost", 0011);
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
