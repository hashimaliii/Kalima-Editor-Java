package DAL;

import java.util.List;

import DTO.FileDTO;

public class DAO implements iDAO {
	iMariaDBDAO mariaDBDAO;
	
	public DAO(iMariaDBDAO mariaDBDAO) {
		this.mariaDBDAO = mariaDBDAO;
	}

	@Override
	public boolean createFileIntoMariaDB(String nameOfFile, String content) {
		return mariaDBDAO.createFileIntoMariaDB(nameOfFile, content);
	}

	@Override
	public boolean updateFilePageIntoMariaDB(int file_id, int page_number, String nameOfFile, String content) {
		return mariaDBDAO.updateFilePageIntoMariaDB(file_id, page_number, nameOfFile, content);
	}

	@Override
	public boolean deleteFileFromMariaDB(int id) {
		return mariaDBDAO.deleteFileFromMariaDB(id);
	}

	@Override
	public List<FileDTO> getFilesFromMariaDB() {
		return mariaDBDAO.getFilesFromMariaDB();
	}

	@Override
	public FileDTO getFileFromMariaDB(int id) {
		return mariaDBDAO.getFileFromMariaDB(id);
	}
	
	@Override
	public boolean importFilesIntoMariaDB() {
		return mariaDBDAO.importFilesIntoMariaDB();
	}
	
}
