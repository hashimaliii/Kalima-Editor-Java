package BLL;

import java.util.ArrayList;
import java.util.List;

import net.oujda_nlp_team.AlKhalil2Analyzer;

public class Root {

    // Extracts the root for each word in the given text
    public static List<String> extractRoots(String text) {
        List<String> roots = new ArrayList<>();
        String[] words = text.split("\\s+"); // Split text into words

        try {
            // Initialize the AlKhalil2Analyzer instance
            AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();

            if (analyzer != null) {
                for (String word : words) {
                    // Get the root for the word
                    String root = analyzer.processToken(word).getAllRootString();

                    if (root != null && !root.isEmpty()) {
                        roots.add("Word: " + word + ", Root: " + root);
                    } else {
                        roots.add("Word: " + word + ", Root: Not found");
                    }
                }
            } else {
                System.err.println("Failed to initialize AlKhalil2Analyzer.");
            }
        } catch (Exception e) {
            System.err.println("Error while extracting roots: " + e.getMessage());
        }
        return roots;
    }

    public static void main(String[] args) {
        String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

        // Extract and display roots.
        List<String> roots = Root.extractRoots(inputText);
        System.out.println("Roots:");
        roots.forEach(System.out::println);
    }
}
