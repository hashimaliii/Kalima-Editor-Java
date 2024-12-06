package BLL;

import java.util.HashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import PL.ViewGUIPO;
import net.oujda_nlp_team.AlKhalil2Analyzer;

public class Stemming {
	private static final Logger logger = LogManager.getLogger(ViewGUIPO.class);
	public static HashMap<String, String> stemWords(String text) {
		HashMap<String, String> stems = new HashMap<>();
		String[] words = text.split("\\s+");
		try {
			AlKhalil2Analyzer analyzer = AlKhalil2Analyzer.getInstance();
			if (analyzer != null) {
				for (String word : words) {
					String stem = analyzer.processToken(word).getAllStemString();
					if (stem != null && !stem.isEmpty()) {
						stems.put(word, stem);
					} else {
						stems.put(word, "N/A");
					}
				}
			} else {
				logger.error("Failed to initialize AlKhalil2Analyzer.");
			}
		} catch (Exception e) {
			logger.error("Error while stemming words: " + e.getMessage());
		}
		return stems;

	}

	public static void main(String[] args) {

		String inputText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";
		HashMap<String, String> stems = Stemming.stemWords(inputText);
		System.out.println("Stems: " + stems.toString());

	}

}
