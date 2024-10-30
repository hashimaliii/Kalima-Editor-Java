package Main;

import BLL.BO;
import BLL.KalimaEditorBO;
import BLL.iBO;
import BLL.iKalimaEditorBO;
import DAL.AbstractDAOFactory;
import DAL.DAOFacade;
import DAL.iDAOFacade;
import DAL.iDAO;
import PL.ViewGUIPO;
import PL.iViewGUIPO;

public class Main {

	public static void main(String[] args) {
		
		// Data Access Layer Objects
		iDAO dao = AbstractDAOFactory.getInstance().createDAO();
		iDAOFacade daoFacade = new DAOFacade(dao);
		
		// Business Logic Layer Objects
		iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(daoFacade);
		iBO bo = new BO(kalimaEditorBO);
		
		// Presentation Layer Objects
		iViewGUIPO viewGUIPO = new ViewGUIPO(bo);
	}
}
