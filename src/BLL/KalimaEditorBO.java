package BLL;

import java.util.List;

import DAL.iDAO;
import DTO.File;

public class KalimaEditorBO implements iKalimaEditorBO {

	iDAO dao;
	
	public KalimaEditorBO(iDAO dao) {
		this.dao = dao;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		try {
			String hashHexa = TextHashCalculator.calculateHash(content);
			List<File> files = dao.getFilesFromMariaDB();
			
			for (File file: files) {
				if (file.getHash().contentEquals(hashHexa))
				{
					return false;
				}
			}
			
			return dao.createFileIntoMariaDB(nameOfFile, hashHexa, content);
		}
		catch (Exception e) {
//			System.out.println(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean updateFile(int id, String nameOfFile, String content) {
		try {
			String hashHexa = TextHashCalculator.calculateHash(content);
			
			return dao.updateFileIntoMariaDB(id, nameOfFile, hashHexa, content);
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

}
