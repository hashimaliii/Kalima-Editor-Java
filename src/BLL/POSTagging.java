package BLL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import PL.ViewGUIPO;
import net.oujda_nlp_team.AlKhalil2Analyzer;
import net.oujda_nlp_team.entity.Result;

public class POSTagging {
	private static final Logger logger = LogManager.getLogger(POSTagging.class);

    // Extracts Part-of-Speech (POS) tags for each word in the given text
    public static HashMap<String, List<String>> extractPOSTags(String text) {
        HashMap<String, List<String>> posTags = new HashMap<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get all possible analysis results for the word
                    List<Result> results = analyzer.processToken(word).getAllResults();

                    List<String> wordTags = new ArrayList<>();
                    if (results != null && !results.isEmpty()) {
                        // Extract POS tags and add them to the list
                    	for (Result result : results) {
                    	    String[] tags = result.getPartOfSpeech().split("\\|");
                    	    for (String tag : tags) {
                    	        wordTags.add(tag);
                    	    }
                    	}

                        posTags.put(word, wordTags);
                    } else {
                        posTags.put(word, wordTags);
                    }
                }
            } else {
				logger.error("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
        	logger.error("Error while extracting POS tags: " + e.getMessage());
        }
        return posTags;
    }

    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display POS tags.
        HashMap<String, List<String>> posTags = POSTagging.extractPOSTags(inputText);
        System.out.println("POS Tags: \n" + posTags.toString());
    }
}
