package BLL;

import java.util.List;

import DAL.Transliteration;

public class TFIDF {

    public static String normalizeText(String text) {
        return Transliteration.removeDiacritics(text);
    }

    public static double termFrequency(String content, String word) {
        content = normalizeText(content);
        word = normalizeText(word);
        String[] allWords = content.split("\\W+");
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
            String[] words = doc.split("\\W+");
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

    public static double tfIdf(String content, List<String> allDocuments, String word) {
        double tf = termFrequency(content, word);
        double idf = inverseDocumentFrequency(allDocuments, word);
        return tf * idf;
    }
}