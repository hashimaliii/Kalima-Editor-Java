package BLL;

import java.util.List;

import DTO.FileDTO;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content);
	public boolean deleteFile(int id);
	public boolean importFiles();
	List<FileDTO> getFiles();
	FileDTO getFile(int id);
}
