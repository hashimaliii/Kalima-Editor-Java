package DAL;

import java.util.List;

import DTO.FileDTO;

public class DAO implements iDAO {
	iMariaDBDAO mariaDBDAO;
	
	public DAO(iMariaDBDAO mariaDBDAO) {
		this.mariaDBDAO = mariaDBDAO;
	}

	@Override
	public boolean createFileIntoMariaDB(String nameOfFile, String hash, String content) {
		return mariaDBDAO.createFileIntoMariaDB(nameOfFile, hash, content);
	}

	@Override
	public boolean updateFileIntoMariaDB(int id, String nameOfFile, String hash, String content) {
		return mariaDBDAO.updateFileIntoMariaDB(id, nameOfFile, hash, content);
	}

	@Override
	public boolean deleteFileFromMariaDB(int id) {
		return mariaDBDAO.deleteFileFromMariaDB(id);
	}

	@Override
	public List<FileDTO> getFilesFromMariaDB() {
		return mariaDBDAO.getFilesFromMariaDB();
	}
}
