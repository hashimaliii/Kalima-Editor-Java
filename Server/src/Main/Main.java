package Main;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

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
		
		try{
			// Data Access Layer Objects
			iDAO dao = AbstractDAOFactory.getInstance().createDAO();
			iDAOFacade daoFacade = new DAOFacade(dao);
			
			// Business Logic Layer Objects
			iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(daoFacade);
			iBO bo = new BO(kalimaEditorBO);
			
			Registry registry = LocateRegistry.createRegistry(1099);
			registry.rebind("BO", bo);
			System.out.println("Server is live");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
