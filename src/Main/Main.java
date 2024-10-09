package Main;

import BLL.KalimaEditorBO;
import BLL.iKalimaEditorBO;
import DAL.DAO;
import DAL.MariaDBDAO;
import DAL.iDAO;
import DAL.iMariaDBDAO;
import PL.ViewGUIPO;
import PL.iViewGUIPO;

public class Main {

	public static void main(String[] args) {
		
		// Data Access Layer Objects
		iMariaDBDAO mariaDBDAO = new MariaDBDAO();
		iDAO dao = new DAO(mariaDBDAO);
		
		// Business Logic Layer Objects
		iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(dao);
		
		// Presentation Layer Objects
		iViewGUIPO viewGUIPO = new ViewGUIPO(kalimaEditorBO);
		
	}

}
