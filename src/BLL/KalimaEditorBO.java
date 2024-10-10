package BLL;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.JFileChooser;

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
	

}
