package DAL;

public class MariaDBDAOFactory extends AbstractDAOFactory {

	public iDAO createDAO() {
		return new MariaDBDAO();
	}
}
