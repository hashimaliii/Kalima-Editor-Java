package BLL;

import java.util.ArrayList;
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
			String hashHexa = TextHashCalculator.calculateHash(content);
			List<FileDTO> files = dao.getFilesFromMariaDB();
			
			for (FileDTO file: files) {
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

	@Override
	public List<FileDTO> getfile(String id) {
		if(id.contentEquals("")) {
			return dao.getFilesFromMariaDB();
		}
		else {
			try {
				int ID = Integer.parseInt(id);
				List<FileDTO> files = dao.getFilesFromMariaDB();
				for(int i = 0; i < files.size(); ++i) {
					if(files.get(i).getId() == ID) {
						List<FileDTO> file = new ArrayList<>();
						file.add(files.get(i));
						return file;
					}
				}
			}
			catch(Exception e) {
				return null;
			}
		}
		return null;
	}

}
