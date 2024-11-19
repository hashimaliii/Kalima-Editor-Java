package BLL;

import java.util.ArrayList;
import java.util.List;

import net.oujda_nlp_team.AlKhalil2Analyzer;
import net.oujda_nlp_team.entity.Result;

public class POSTagging {

    // Extracts Part-of-Speech (POS) tags for each word in the given text
    public static List<String> extractPOSTags(String text) {
        List<String> posTags = new ArrayList<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get all possible analysis results for the word
                    List<Result> results = analyzer.processToken(word).getAllResults();

                    if (results != null && !results.isEmpty()) {
                        // Extract POS tags and add them to the list
                        String[] tags = results.get(0).getPartOfSpeech().split("\\|");
                        for (String tag : tags) {
                            posTags.add("Word: " + word + ", POS Tag: " + tag);
                        }
                    } else {
                        posTags.add("Word: " + word + ", POS Tag: None");
                    }
                }
            } else {
                System.err.println("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
            System.err.println("Error while extracting POS tags: " + e.getMessage());
        }
        return posTags;
    }

    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display POS tags.
        List<String> posTags = POSTagging.extractPOSTags(inputText);
        System.out.println("POS Tags:");
        posTags.forEach(System.out::println);
    }
}
