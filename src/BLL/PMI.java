package BLL;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.PageDTO;

public class PMI {

    private static double singleEventProbability(String content, String word) {
        content = TFIDF.normalizeText(content);
        word = TFIDF.normalizeText(word);
        return TFIDF.termFrequency(content, word);
    }

    private static double jointProbabilityOf2EventsOccuringTogether(String content, String word1, String word2) {
        content = TFIDF.normalizeText(content);
        word1 = TFIDF.normalizeText(word1);
        word2 = TFIDF.normalizeText(word2);
        long count = 0;
        String[] allWords = content.split("\\W+");
        for (int i = 0; i < allWords.length - 1; i++) {
            if (allWords[i].equalsIgnoreCase(word1) && allWords[i + 1].equalsIgnoreCase(word2)) {
                count++;
            }
        }
        return ((double) count) / (allWords.length - 1);
    }

    public static double pointWiseMutualInformation(String content, String word1, String word2) {
        double event1 = singleEventProbability(content, word1);
        double event2 = singleEventProbability(content, word2);
        double jointEvent = jointProbabilityOf2EventsOccuringTogether(content, word1, word2);
        if (event1 == 0 || event2 == 0 || jointEvent == 0) {
            return 0;
        }
        return Math.log(jointEvent / (event1 * event2)) / Math.log(2);
    }

    public static Map<String, Map<String, Double>> getPairWiseFrequency(String content) {
        content = content.toLowerCase();
    	Map<String, Map<String, Double>> frequency = new HashMap<>();
        String[] allWords = content.split("\\W+");
        for (int i = 0; i < allWords.length - 1; i++) {
                frequency.putIfAbsent(allWords[i], new HashMap<>());
                frequency.get(allWords[i]).putIfAbsent(allWords[i+1], pointWiseMutualInformation(content, allWords[i], allWords[i+1]));
        }
        return frequency;
    }
    
    public static Map<String, Map<String, Double>> getPairWiseFrequency(PageDTO page) {
        String content = page.getContent();
        return getPairWiseFrequency(content);
    }
    
    public static Map<String, Map<String, Double>> getPairWiseFrequency(List<PageDTO> page) {
        String content = "";
        for (PageDTO p : page) {
            content += p.getContent();	
        }
        return getPairWiseFrequency(content);
    }

//    public static void main(String[] args) {
//        String content = "This is My Name. This Is Your Name. This Is Is This";
//        Map<String, Map<String, Double>> frequency = getPairWiseFrequency(content);
//
//        for (String word1 : frequency.keySet()) {
//            for (String word2 : frequency.get(word1).keySet()) {
//                System.out.println("Pair (" + word1 + ", " + word2 + ") frequency: " + frequency.get(word1).get(word2));
//            }
//        }
//    }
}