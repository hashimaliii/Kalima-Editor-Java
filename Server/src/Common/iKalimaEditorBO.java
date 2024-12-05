package Common;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface iKalimaEditorBO extends Remote {

	public boolean createFile(String nameOfFile, String content) throws RemoteException ;

	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) throws RemoteException ;

	public boolean deleteFile(int id) throws RemoteException ;

	public int importFiles(List<FileDTO> files) throws RemoteException ;

	public List<SearchDTO> searchWord(String word) throws RemoteException ;

	public List<SearchDTO> searchWord(String word, int id) throws RemoteException ;

	public List<FileDTO> getFiles() throws RemoteException ;

	public FileDTO getFile(int id) throws RemoteException ;

	public HashMap<String, String> extractLemmas(String text) throws RemoteException ;

	public HashMap<String, List<String>> extractPOSTags(String text) throws RemoteException ;

	public HashMap<String, String> extractRoots(String text) throws RemoteException ;

	public HashMap<String, String> stemText(String text) throws RemoteException ;

	public List<String> segmentText(String text) throws RemoteException ;

	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page) throws RemoteException ;

	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> page) throws RemoteException ;

	public double tfIdf(String content, List<String> allDocuments, String word) throws RemoteException ;
	
	public String removeDiacritics(String text) throws RemoteException ;
}