package BLL;

import java.util.List;

import DAL.iDAO;
import DTO.FileDTO;

public class KalimaEditorBO implements iKalimaEditorBO {

	iDAO dao;
	
	public KalimaEditorBO(iDAO dao) {
		this.dao = dao;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		try {
			return dao.createFileIntoMariaDB(nameOfFile, content);
		}
		catch (Exception e) {
//			System.out.println(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) {
		try {
			return dao.updateFilePageIntoMariaDB(file_id, page_number, nameOfFile, content);
		}
		catch (Exception e) {
//			System.out.println(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean deleteFile(int id) {
		try {
			return dao.deleteFileFromMariaDB(id);
		}
		catch (Exception e) {
//			System.out.println(e.getMessage());
			return false;
		}
	}

	@Override
	public FileDTO getFile(int id) {
		return dao.getFileFromMariaDB(id);
	}

	@Override
	public List<FileDTO> getFiles() {
		return dao.getFilesFromMariaDB();
	}

	@Override
	public boolean importFiles() {
		return dao.importFilesIntoMariaDB();
	}

}
