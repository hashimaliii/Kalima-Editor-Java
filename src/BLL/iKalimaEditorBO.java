package BLL;

import java.util.List;

import DTO.FileDTO;
import DTO.SearchDTO;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content);
	public boolean deleteFile(int id);
	public boolean importFiles();
	public List<SearchDTO> searchWord(String word);
	public List<SearchDTO> searchWord(String word, int id);
	public List<FileDTO> getFiles();
	public FileDTO getFile(int id);
	public List<String> extractLemmas(String text);
	public List<String> extractPOSTags(String text);
	public List<String> extractRoots(String text);
}
