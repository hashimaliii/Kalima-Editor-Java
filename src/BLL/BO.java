package BLL;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.FileDTO;
import DTO.PageDTO;
import DTO.SearchDTO;

public class BO implements iBO {

	iKalimaEditorBO kalimaEditorBO;

	public BO(iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		boolean result = kalimaEditorBO.createFile(nameOfFile, content);
		return result;
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) {
		boolean result = kalimaEditorBO.updateFile(file_id, page_number, nameOfFile, content);
		return result;
	}

	@Override
	public boolean deleteFile(int id) {
		boolean result = kalimaEditorBO.deleteFile(id);
		return result;
	}

	@Override
	public int importFiles(List<FileDTO> files) {
		int fileCount = kalimaEditorBO.importFiles(files);
		return fileCount;
	}

	@Override
	public List<FileDTO> getFiles() {
		List<FileDTO> files = kalimaEditorBO.getFiles();
		return files;
	}

	@Override
	public FileDTO getFile(int id) {
		FileDTO file = kalimaEditorBO.getFile(id);
		return file;
	}

	@Override
	public List<SearchDTO> searchWord(String word) {
		List<SearchDTO> search = this.kalimaEditorBO.searchWord(word);
		return search;
	}

	@Override
	public List<SearchDTO> searchWord(String word, int id) {
		List<SearchDTO> search = this.kalimaEditorBO.searchWord(word, id);
		return search;
	}

	@Override
	public HashMap<String, String> extractLemmas(String text) {
		HashMap<String, String> lemmas = this.kalimaEditorBO.extractLemmas(text);
		return lemmas;
	}

	@Override
	public HashMap<String, List<String>> extractPOSTags(String text) {
		HashMap<String, List<String>> POSTags = this.kalimaEditorBO.extractPOSTags(text);
		return POSTags;
	}

	@Override
	public HashMap<String, String> extractRoots(String text) {
		HashMap<String, String> roots = this.kalimaEditorBO.extractRoots(text);
		return roots;
	}

	@Override
	public HashMap<String, String> stemText(String text) {
		HashMap<String, String> stem = this.kalimaEditorBO.stemText(text);
		return stem;
	}

	@Override
	public List<String> segmentText(String text) {
		List<String> segments = this.kalimaEditorBO.segmentText(text);
		return segments;
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page) {
		Map<String, Map<String, double[]>> frequency = this.kalimaEditorBO.getPairWiseFrequency(page);
		return frequency;
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> pages) {
		Map<String, Map<String, double[]>> frequency = this.kalimaEditorBO.getPairWiseFrequency(pages);
		return frequency;
	}

	@Override
	public double tfIdf(String content, List<String> allDocuments, String word) {
		double tfidf = this.kalimaEditorBO.tfIdf(content, allDocuments, word);
		return tfidf;
	}

	@Override
	public String removeDiacritics(String text) {

		String diacriticsAndSymbols = "[\\u0610-\\u061A\\u064B-\\u065F\\u06D6-\\u06DC\\u06DF-\\u06E8\\u06EA-\\u06ED\\u0670\\u0653\\u0654\\u06E5\\u06E6\\u0652]";
		String normalizedText = text.replaceAll(diacriticsAndSymbols, "").replace("ـ", "");
		return normalizedText;
	}
}
