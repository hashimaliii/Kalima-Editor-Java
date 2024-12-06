package BLL;

import java.util.HashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import PL.ViewGUIPO;
import net.oujda_nlp_team.AlKhalil2Analyzer;

public class Lemmatization {
	private static final Logger logger = LogManager.getLogger(Lemmatization.class);
	// Extracts the lemma for each word in the given text
    public static HashMap<String, String> extractLemmas(String text) {
        HashMap<String, String> lemmas = new HashMap<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get the lemma for the word
                    String lemma = analyzer.processToken(word).getAllLemmasString();

                    if (lemma != null && !lemma.isEmpty()) {
                        lemmas.put(word, lemma);
                    } else {
                    	lemmas.put(word, "N/A");
                    }
                }
            } else {
    			logger.error("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
        	logger.error("Error while extracting lemmas: " + e.getMessage());
        }
        return lemmas;
    }
    
    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display lemmas.
        HashMap<String, String> lemmas = Lemmatization.extractLemmas(inputText);
        System.out.println("Lemmas: \n" + lemmas.toString());
    }
}
