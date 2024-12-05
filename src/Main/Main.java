package Main;

import BLL.BO;
import BLL.KalimaEditorBO;
import BLL.iBO;
import BLL.iKalimaEditorBO;
import DAL.AbstractDAOFactory;
import DAL.DAOFacade;
import DAL.iDAO;
import DAL.iDAOFacade;
import PL.PLFacade;
import PL.ViewGUIPO;
import PL.iPLFacade;
import PL.iViewGUIPO;

public class Main {

	public static void main(String[] args) {

		try {
			// Data Access Layer Objects
			iDAO dao = AbstractDAOFactory.getInstance().createDAO();
			iDAOFacade daoFacade = new DAOFacade(dao);

			// Business Logic Layer Objects
			iKalimaEditorBO kalimaEditorBO = new KalimaEditorBO(daoFacade);
			iBO bo = new BO(kalimaEditorBO);

			iViewGUIPO viewGUIPO = new ViewGUIPO(bo);
			iPLFacade plFacade = new PLFacade(viewGUIPO);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
