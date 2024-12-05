package BLL;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.FileDTO;
import DTO.PageDTO;
import DTO.SearchDTO;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);

	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content);

	public boolean deleteFile(int id);

	public int importFiles(List<FileDTO> files);

	public List<SearchDTO> searchWord(String word);

	public List<SearchDTO> searchWord(String word, int id);

	public List<FileDTO> getFiles();

	public FileDTO getFile(int id);

	public HashMap<String, String> extractLemmas(String text);

	public HashMap<String, List<String>> extractPOSTags(String text);

	public HashMap<String, String> extractRoots(String text);

	public HashMap<String, String> stemText(String text);

	public List<String> segmentText(String text);

	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page);

	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> page);

	public double tfIdf(String content, List<String> allDocuments, String word);

	public String removeDiacritics(String text);
}