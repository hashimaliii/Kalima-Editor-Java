package BLL;

import java.util.Arrays;
import java.util.List;

import DAL.Transliteration;

public class TFIDF {

	public static String normalizeText(String text) {
		return Transliteration.removeDiacritics(text);
	}

	public static double termFrequency(String content, String word) {
		content = normalizeText(content);
		word = normalizeText(word);
		String[] allWords = content.split("[ .]");
		long count = 0;
		for (String s : allWords) {
			if (s.equalsIgnoreCase(word)) {
				count++;
			}
		}
		return ((double) count) / allWords.length;
	}

	public static double inverseDocumentFrequency(List<String> allDocuments, String word) {
		word = normalizeText(word);
		long count = 0;
		for (String doc : allDocuments) {
			doc = normalizeText(doc);
			String[] words = doc.split("[ .]");
			for (String s : words) {
				if (s.equalsIgnoreCase(word)) {
					count++;
					break;
				}
			}
		}
		if (count == 0) {
			return 0;
		}
		return Math.log((double) allDocuments.size() / (count));
	}
	
	// Return VAlue Of TFIDF Of The Passed Word
	public static double tfIdf(String content, List<String> allDocuments, String word) {
		double tf = termFrequency(content, word);
		double idf = inverseDocumentFrequency(allDocuments, word);
		return tf * idf;
	}

//	public static void main(String[] args) {
//		String content1 = "هذا نص تجريبي يحتوي على عدة كلمات. هذا النص للاختبار.";
//		String content2 = "هذا نص تجريبي آخر يحتوي على كلمات مختلفة. الاختبار مهم.";
//		String content3 = "يتم استخدام النص التجريبي لأغراض الاختبار.";
//		List<String> allDocuments = Arrays.asList(content1, content2, content3);
//		TFIDF calculator = new TFIDF();
//		String term = "كلمات";
//		double tfidf = calculator.tfIdf(content1, allDocuments, term);
//		System.out.println("TF-IDF for term '" + term + "' in content1: " + tfidf);
//	}
}