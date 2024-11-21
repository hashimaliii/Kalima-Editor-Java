package BLL;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.FileDTO;
import DTO.PageDTO;
import DTO.SearchDTO;

public class BO implements iBO {
	
	iKalimaEditorBO kalimaEditorBO;
	
	public BO (iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		return kalimaEditorBO.createFile(nameOfFile, content);
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) {
		return kalimaEditorBO.updateFile(file_id, page_number, nameOfFile, content);
	}

	@Override
	public boolean deleteFile(int id) {
		return kalimaEditorBO.deleteFile(id);
	}

	@Override
	public boolean importFiles() {
		return kalimaEditorBO.importFiles();
	}

	@Override
	public List<FileDTO> getFiles() {
		return kalimaEditorBO.getFiles();
	}

	@Override
	public FileDTO getFile(int id) {
		return kalimaEditorBO.getFile(id);
	}

	@Override
	public List<SearchDTO> searchWord(String word) {
		return this.kalimaEditorBO.searchWord(word);
	}

	@Override
	public List<SearchDTO> searchWord(String word, int id) {
		return this.kalimaEditorBO.searchWord(word, id);
	}

	@Override
	public HashMap<String, String> extractLemmas(String text) {
		return this.kalimaEditorBO.extractLemmas(text);
	}

	@Override
	public HashMap<String, List<String>> extractPOSTags(String text) {
		return this.kalimaEditorBO.extractPOSTags(text);
	}

	@Override
	public HashMap<String, String> extractRoots(String text) {
		return this.kalimaEditorBO.extractRoots(text);
	}

	@Override
	public HashMap<String, String> stemText(String text) {
		return Stemming.stemWords(text);
	}

	@Override
	public List<String> segmentText(String text) {
		return Segmentation.segments(text);
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(PageDTO page) {
		return PMI_PKL.getPairWisePMIPKL(page);
	}

	@Override
	public Map<String, Map<String, double[]>> getPairWiseFrequency(List<PageDTO> pages) {
		return PMI_PKL.getPairWisePMIPKL(pages);
	}

	@Override
	public double tfIdf(String content, List<String> allDocuments, String word) {
		return TFIDF.tfIdf(content, allDocuments, word);
	}
}
