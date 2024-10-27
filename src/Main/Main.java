package Main;

import BLL.BO;
import BLL.KalimaEditorBO;
import BLL.iBO;
import BLL.iKalimaEditorBO;
import DAL.AbstractDAOFactory;
import DAL.DAO;
import DAL.iDAO;
import DAL.iMariaDBDAO;
import PL.ViewGUIPO;
import PL.iViewGUIPO;

public class Main {

	public static void main(String[] args) {
		
		// Data Access Layer Objects
		iMariaDBDAO mariaDBDAO = AbstractDAOFactory.getInstance().createMariaDBDAO();
		iDAO dao = new DAO(mariaDBDAO);
		
		// Business Logic Layer Objects
		iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(dao);
		iBO bo = new BO(kalimaEditorBO);
		
		// Presentation Layer Objects
		iViewGUIPO viewGUIPO = new ViewGUIPO(bo);
		
	}

}
