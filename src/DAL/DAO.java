package DAL;

public class DAO implements iDAO {
	iMariaDBDAO mariaDBDAO;
	
	public DAO(iMariaDBDAO mariaDBDAO) {
		this.mariaDBDAO = mariaDBDAO;
	}
}
