package BLL;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Common.FileDTO;
import Common.PageDTO;
import Common.SearchDTO;
import Common.iBO;
import Common.iKalimaEditorBO;

public class BO extends UnicastRemoteObject implements iBO {

	iKalimaEditorBO kalimaEditorBO;

	public BO(iKalimaEditorBO kalimaEditorBO) throws RemoteException {
		this.kalimaEditorBO = kalimaEditorBO;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) throws RemoteException {
		return kalimaEditorBO.createFile(nameOfFile, content);
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) throws RemoteException {
		return kalimaEditorBO.updateFile(file_id, page_number, nameOfFile, content);
	}

	@Override
	public boolean deleteFile(int id) throws RemoteException {
		return kalimaEditorBO.deleteFile(id);
	}

	@Override
	public int importFiles(List<FileDTO> files) throws RemoteException {
		return kalimaEditorBO.importFiles(files);
	}

	@Override
	public List<FileDTO> getFiles() throws RemoteException {
		return kalimaEditorBO.getFiles();
	}

	@Override
	public FileDTO getFile(int id) throws RemoteException {
		return kalimaEditorBO.getFile(id);
	}

	@Override
	public List<SearchDTO> searchWord(String word) throws RemoteException {
		return this.kalimaEditorBO.searchWord(word);
	}

	@Override
	public List<SearchDTO> searchWord(String word, int id) throws RemoteException {
		return this.kalimaEditorBO.searchWord(word, id);
	}

	@Override
	public HashMap<String, String> extractLemmas(String text) throws RemoteException {
		return this.kalimaEditorBO.extractLemmas(text);
	}

	@Override
	public HashMap<String, List<String>> extractPOSTags(String text) throws RemoteException {
		return this.kalimaEditorBO.extractPOSTags(text);
	}

	@Override
	public HashMap<String, String> extractRoots(String text) throws RemoteException {
		return this.kalimaEditorBO.extractRoots(text);
	}

	@Override
	public HashMap<String, String> stemText(String text) throws RemoteException {
		return this.kalimaEditorBO.stemText(text);
	}

	@Override
	public List<String> segmentText(String text) throws RemoteException {
		return this.kalimaEditorBO.segmentText(text);
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page) throws RemoteException {
		return this.kalimaEditorBO.getPairWiseFrequency(page);
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> pages) throws RemoteException {
		return this.kalimaEditorBO.getPairWiseFrequency(pages);
	}

	@Override
	public double tfIdf(String content, List<String> allDocuments, String word) throws RemoteException {
		return this.kalimaEditorBO.tfIdf(content, allDocuments, word);
	}

	@Override
	public String removeDiacritics(String text) throws RemoteException {

		String diacriticsAndSymbols = "[\\u0610-\\u061A\\u064B-\\u065F\\u06D6-\\u06DC\\u06DF-\\u06E8\\u06EA-\\u06ED\\u0670\\u0653\\u0654\\u06E5\\u06E6\\u0652]";
		return text.replaceAll(diacriticsAndSymbols, "").replace("ـ", "");
	}
}
