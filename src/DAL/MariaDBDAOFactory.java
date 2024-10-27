package DAL;

public class MariaDBDAOFactory extends AbstractDAOFactory {

	public iMariaDBDAO createMariaDBDAO() {
		return new MariaDBDAO();
	}
}
