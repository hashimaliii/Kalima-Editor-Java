package DAL;

import java.util.List;

import Common.FileDTO;

public interface iDAO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFilePage(int file_id, int page_number, String nameOfFile, String content);
	public int importFiles(List<FileDTO> files);
	public boolean deleteFile(int id);
	public List<FileDTO> getFiles();
	public FileDTO getFile(int id);
}