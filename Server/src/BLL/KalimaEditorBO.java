package BLL;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Common.FileDTO;
import Common.PageDTO;
import Common.SearchDTO;
import Common.iKalimaEditorBO;
import DAL.Transliteration;
import DAL.iDAOFacade;

public class KalimaEditorBO implements iKalimaEditorBO {

	private static final Logger logger = LogManager.getLogger(KalimaEditorBO.class);
	
	iDAOFacade dao;
	private final int minSearchCharacter = 3;
	private final int searchPrefixPostfixWordCount = 3;

	public KalimaEditorBO(iDAOFacade dao){
		this.dao = dao;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		try {
			return dao.createFile(nameOfFile, content);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) {
		try {
			return dao.updateFilePage(file_id, page_number, nameOfFile, content);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean deleteFile(int id) {
		try {
			return dao.deleteFile(id);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return false;
		}
	}

	@Override
	public FileDTO getFile(int id) {
		return dao.getFile(id);
	}

	@Override
	public List<FileDTO> getFiles() {
		return dao.getFiles();
	}

	@Override
	public int importFiles(List<FileDTO> files) {
		return dao.importFiles(files);
	}

//  GPT
//	public List<SearchDTO> searchWord(String phrase, int id) throws RemoteException {
//	    List<SearchDTO> found = new ArrayList<>();
//	    if (phrase.length() < minSearchCharacter) {
//	        return found;
//	    }
//	    FileDTO file = this.getFile(id);
//	    if (file == null) {
//	        return found;
//	    }
//	    Pattern pattern = Pattern.compile(Pattern.quote(phrase), Pattern.CASE_INSENSITIVE);
//	    for (PageDTO page : file.getPages()) {
//	        String content = page.getContent();
//	        Matcher matcher = pattern.matcher(content);
//	        while (matcher.find()) {
//	            int start = matcher.start();
//	            int end = matcher.end();
//	            String[] allWords = content.split("[ .]");
//	            int wordIndex = content.substring(0, start).split("[ .]").length - 1;
//	            found.add(new SearchDTO(file.getId(), file.getName(), page.getPage_number(), this.getPrefixPostfix(allWords, wordIndex, 3)));
//	        }
//	    }
//	    for (SearchDTO sd : found) {
//	        System.out.println(sd.getPrefixPostfix() + "\n");
//	    }
//	    return found;
//	}

	@Override
	public List<SearchDTO> searchWord(String phrase, int id) throws RemoteException {
		List<SearchDTO> found = new ArrayList<>();
		if (phrase.length() < minSearchCharacter) {
			return found;
		}
		FileDTO file = this.getFile(id);
		if (file == null) {
			return found;
		}
		for (PageDTO page : file.getPages()) {
			String content = page.getContent();
			String[] allWords = content.split("[ .]");
			String[] searchWords = phrase.split(" ");
			for (int i = 0; i < allWords.length; i++) {
				int middle = (2 * i + searchWords.length) / 2;
				boolean match = true;
				for (int j = 0; j < searchWords.length; j++) {
					if (i + j >= allWords.length || !allWords[i + j].contains(searchWords[j])) {
						match = false;
						break;
					}
				}
				if (match) {
					found.add(new SearchDTO(file.getId(), file.getName(), page.getPage_number(), this.getPrefixPostfix(
							allWords, middle, this.searchPrefixPostfixWordCount + searchWords.length / 2)));
				}
			}
		}
		return found;
	}

	@Override
	public List<SearchDTO> searchWord(String phrase) throws RemoteException {
		List<SearchDTO> found = new ArrayList<>();
		if (phrase == null || phrase.length() < minSearchCharacter) {
			return found;
		}
		List<FileDTO> files = this.getFiles();
		if (files == null || files.size() == 0) {
			return found;
		}
		for (FileDTO file : files) {
			found.addAll(this.searchWord(phrase, file.getId()));
		}
		// For Testing output
//		for (SearchDTO sd : found) {
//			System.out.println(sd.getPrefixPostfix() + "\n");
//		}
		return found;
	}

	// ُولَـٰئِكَ
	private String getPrefixPostfix(String[] allWords, int index, int n) {  // Function To Return Found Word Some
																			// Previous And After n Words
		String line = "";
		int i = index - n;
		if (i < 0) {
			i = 0;
		}
		int limit = index + n + 1;
		if (limit > allWords.length) {
			limit = allWords.length;
		}
		for (; i < limit; i++) {
			line += allWords[i] + " ";
		}
		return line;
	}

	@Override
	public HashMap<String, String> extractLemmas(String text) {
		return Lemmatization.extractLemmas(text);
	}

	@Override
	public HashMap<String, List<String>> extractPOSTags(String text) {
		return POSTagging.extractPOSTags(text);
	}

	@Override
	public HashMap<String, String> extractRoots(String text) {
		return Root.extractRoots(text);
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

	@Override
	public String removeDiacritics(String text) {
		return Transliteration.removeDiacritics(text);
	}
}