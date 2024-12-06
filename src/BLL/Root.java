package BLL;

import java.util.HashMap;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import PL.ViewGUIPO;
import net.oujda_nlp_team.AlKhalil2Analyzer;

public class Root {

	private static final Logger logger = LogManager.getLogger(ViewGUIPO.class);
    // Extracts the root for each word in the given text
    public static HashMap<String, String> extractRoots(String text) {
        HashMap<String, String> roots = new HashMap<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get the root for the word
                    String root = analyzer.processToken(word).getAllRootString();

                    if (root != null && !root.isEmpty()) {
                        roots.put(word, root);
                    } else {
                        roots.put(word, "NA");
                    }
                }
            } else {
            	logger.error("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
        	logger.error("Error while extracting roots: " + e.getMessage());
        }
        return roots;
    }

    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display roots.
        HashMap<String, String> roots = Root.extractRoots(inputText);
        System.out.println("Roots: \n" + roots.toString());
    }
}
