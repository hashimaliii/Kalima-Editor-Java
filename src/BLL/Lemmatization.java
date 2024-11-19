package BLL;

import java.util.ArrayList;
import java.util.List;

import net.oujda_nlp_team.AlKhalil2Analyzer;

public class Lemmatization {
	// Extracts the lemma for each word in the given text
    public static List<String> extractLemmas(String text) {
        List<String> lemmas = new ArrayList<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get the lemma for the word
                    String lemma = analyzer.processToken(word).getAllLemmasString();

                    if (lemma != null && !lemma.isEmpty()) {
                        lemmas.add("Word: " + word + ", Lemma: " + lemma);
                    } else {
                        lemmas.add("Word: " + word + ", Lemma: Not found");
                    }
                }
            } else {
                System.err.println("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
            System.err.println("Error while extracting lemmas: " + e.getMessage());
        }
        return lemmas;
    }
    
    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display lemmas.
        List<String> lemmas = Lemmatization.extractLemmas(inputText);
        System.out.println("Lemmas:");
        lemmas.forEach(System.out::println);
    }
}
