package BLL;

import java.util.List;

import DTO.FileDTO;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content);
	public boolean deleteFile(int id);
	public boolean importFiles();
	public List<FileDTO> getFiles();
	public FileDTO getFile(int id);
}
