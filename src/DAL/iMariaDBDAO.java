package DAL;

import java.util.List;

import DTO.FileDTO;

public interface iMariaDBDAO {

	public boolean createFileIntoMariaDB(String nameOfFile, String content);
	public boolean updateFileIntoMariaDB(int id, String nameOfFile, String content);
	public boolean importFilesIntoMariaDB();
	public boolean deleteFileFromMariaDB(int id);
	public List<FileDTO> getFilesFromMariaDB();
	public FileDTO getFileFromMariaDB(int id);
}
