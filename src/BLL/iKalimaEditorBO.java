package BLL;

import java.util.List;

import DTO.FileDTO;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFile(int id, String nameOfFile, String content);
	public boolean deleteFile(int id);
	List<FileDTO> getfile(String id);
}
