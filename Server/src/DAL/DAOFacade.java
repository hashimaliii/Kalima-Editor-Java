package DAL;

import java.util.List;

import Common.FileDTO;

public class DAOFacade implements iDAOFacade {
	iDAO dao;
	
	public DAOFacade(iDAO dao) {
		this.dao = dao;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		return dao.createFile(nameOfFile, content);
	}

	@Override
	public boolean updateFilePage(int file_id, int page_number, String nameOfFile, String content) {
		return dao.updateFilePage(file_id, page_number, nameOfFile, content);
	}

	@Override
	public boolean deleteFile(int id) {
		return dao.deleteFile(id);
	}

	@Override
	public List<FileDTO> getFiles() {
		return dao.getFiles();
	}

	@Override
	public FileDTO getFile(int id) {
		return dao.getFile(id);
	}
	
	@Override
	public int importFiles(List<FileDTO> files) {
		return dao.importFiles(files);
	}
}
