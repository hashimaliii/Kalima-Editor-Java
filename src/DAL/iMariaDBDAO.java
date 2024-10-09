package DAL;

import java.util.List;

import DTO.File;

public interface iMariaDBDAO {

	public boolean createFileIntoMariaDB(String nameOfFile, String hash, String content);
	public boolean updateFileIntoMariaDB(int id, String nameOfFile, String hash, String content);
	public boolean deleteFileFromMariaDB(int id);
	public List<File> getFilesFromMariaDB();
}
