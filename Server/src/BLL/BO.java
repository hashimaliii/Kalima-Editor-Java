package BLL;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Common.FileDTO;
import Common.PageDTO;
import Common.SearchDTO;
import Common.iBO;
import Common.iKalimaEditorBO;
import Common.iPLFacade;

public class BO extends UnicastRemoteObject implements iBO {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5780592144157560902L;
	
	private static final Logger logger = LogManager.getLogger(BO.class);
	iKalimaEditorBO kalimaEditorBO;
	iPLFacade currClient;

	public BO(iKalimaEditorBO kalimaEditorBO) throws RemoteException {
		this.kalimaEditorBO = kalimaEditorBO;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) throws RemoteException {
		boolean result = kalimaEditorBO.createFile(nameOfFile, content);
		return result;
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) throws RemoteException {
		boolean result = kalimaEditorBO.updateFile(file_id, page_number, nameOfFile, content);
		return result;
	}

	@Override
	public boolean deleteFile(int id) throws RemoteException {
		boolean result = kalimaEditorBO.deleteFile(id);
		return result;
	}

	@Override
	public int importFiles(List<FileDTO> files) throws RemoteException {
		int fileCount = 0;
		int progress = 0;
		for (FileDTO file : files) {
			List<FileDTO> f = new ArrayList<>();
			f.add(file);
			fileCount += kalimaEditorBO.importFiles(f);
			progress++;
			notifyImportProgress(progress);
		}	
		notify("Import Completed");
		return fileCount;
	}

	@Override
	public List<FileDTO> getFiles() throws RemoteException {
		List<FileDTO> files = kalimaEditorBO.getFiles();
		return files;
	}

	@Override
	public FileDTO getFile(int id) throws RemoteException {
		FileDTO file = kalimaEditorBO.getFile(id);
		return file;
	}

	@Override
	public List<SearchDTO> searchWord(String word) throws RemoteException {
		List<SearchDTO> search = this.kalimaEditorBO.searchWord(word);
		return search;
	}

	@Override
	public List<SearchDTO> searchWord(String word, int id) throws RemoteException {
		List<SearchDTO> search = this.kalimaEditorBO.searchWord(word, id);
		return search;
	}

	@Override
	public HashMap<String, String> extractLemmas(String text) throws RemoteException {
		HashMap<String, String> lemmas = this.kalimaEditorBO.extractLemmas(text);
		return lemmas;
	}

	@Override
	public HashMap<String, List<String>> extractPOSTags(String text) throws RemoteException {
		HashMap<String, List<String>> POSTags = this.kalimaEditorBO.extractPOSTags(text);
		return POSTags;
	}

	@Override
	public HashMap<String, String> extractRoots(String text) throws RemoteException {
		HashMap<String, String> roots = this.kalimaEditorBO.extractRoots(text);
		return roots;
	}

	@Override
	public HashMap<String, String> stemText(String text) throws RemoteException {
		HashMap<String, String> stem = this.kalimaEditorBO.stemText(text);
		return stem;
	}

	@Override
	public List<String> segmentText(String text) throws RemoteException {
		List<String> segments = this.kalimaEditorBO.segmentText(text);
		return segments;
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page) throws RemoteException {
		Map<String, Map<String, double[]>> frequency = this.kalimaEditorBO.getPairWiseFrequency(page);
		return frequency;
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> pages) throws RemoteException {
		Map<String, Map<String, double[]>> frequency = this.kalimaEditorBO.getPairWiseFrequency(pages);
		return frequency;
	}

	@Override
	public double tfIdf(String content, List<String> allDocuments, String word) throws RemoteException {
		double tfidf = this.kalimaEditorBO.tfIdf(content, allDocuments, word);
		return tfidf;
	}

	@Override
	public String removeDiacritics(String text) throws RemoteException {

		String diacriticsAndSymbols = "[\\u0610-\\u061A\\u064B-\\u065F\\u06D6-\\u06DC\\u06DF-\\u06E8\\u06EA-\\u06ED\\u0670\\u0653\\u0654\\u06E5\\u06E6\\u0652]";
		String normalizedText = text.replaceAll(diacriticsAndSymbols, "").replace("ـ", "");
		return normalizedText;
	}
	
	public boolean registerClient(iPLFacade client) throws RemoteException {
		try
		{
			this.currClient = client;
			notify("Client Registered");
			logger.info("Client Registered");
			return true;
		}
		catch (Exception e) {
			notify("Client not Registered");
			logger.error("Client not Registered");
			return false;
		}
	}
	
	public void notify(String text) throws RemoteException {
		this.currClient.showMessage(text);
	}

	@Override
	public void notifyImportProgress(int progress) throws RemoteException {
		this.currClient.notifyImportProgress(progress);
	}
}