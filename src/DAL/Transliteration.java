package DAL;

import java.util.HashMap;
import java.util.Map;

public class Transliteration {
    
    private static final Map<Character, String> arabicToLatinMap = new HashMap<>();

    static {
        // Base consonants and vowels
        arabicToLatinMap.put('ا', "aa"); // "a" as in dad
        arabicToLatinMap.put('ب', "b");
        arabicToLatinMap.put('ت', "t");
        arabicToLatinMap.put('ث', "th"); // as in "think"
        arabicToLatinMap.put('ج', "j");
        arabicToLatinMap.put('ح', "H"); // aspirated h
        arabicToLatinMap.put('خ', "kh");
        arabicToLatinMap.put('د', "d");
        arabicToLatinMap.put('ذ', "dh"); // "th" as in "this"
        arabicToLatinMap.put('ر', "r");
        arabicToLatinMap.put('ز', "z");
        arabicToLatinMap.put('س', "s");
        arabicToLatinMap.put('ش', "sh");
        arabicToLatinMap.put('ص', "S"); // "S" darkens the "a" sound
        arabicToLatinMap.put('ض', "D"); // "D" darkens the "a" sound
        arabicToLatinMap.put('ط', "T"); // "T" darkens the "a" sound
        arabicToLatinMap.put('ظ', "DH"); // "DH" darkens the "a" sound
        arabicToLatinMap.put('ع', "a");
        arabicToLatinMap.put('غ', "gh");
        arabicToLatinMap.put('ف', "f");
        arabicToLatinMap.put('ق', "q");
        arabicToLatinMap.put('ك', "k");
        arabicToLatinMap.put('ل', "l");
        arabicToLatinMap.put('م', "m");
        arabicToLatinMap.put('ن', "n");
        arabicToLatinMap.put('ه', "h");
        arabicToLatinMap.put('و', "w"); // or "uu" or "aw" based on context
        arabicToLatinMap.put('ي', "y"); // or "ii" based on context
        arabicToLatinMap.put('ء', "'"); // apostrophe for hamza

        // Short vowels and harakats
        arabicToLatinMap.put('َ', "a");   // Fatha
        arabicToLatinMap.put('ُ', "u");   // Damma
        arabicToLatinMap.put('ِ', "i");   // Kasra
        arabicToLatinMap.put('ً', "an");  // Tanween Fath (double Fatha)
        arabicToLatinMap.put('ٌ', "un");  // Tanween Damm (double Damma)
        arabicToLatinMap.put('ٍ', "in");  // Tanween Kasr (double Kasra)
        arabicToLatinMap.put('ْ', "");    // Sukun (no vowel)
        arabicToLatinMap.put('ّ', "");    // Shadda (will be handled separately in code)

        arabicToLatinMap.put('ٰ', "aa");  // Superscript Alef
    }
    
    private static String removeDiacritics(String text) {
    	
    	String diacriticsAndSymbols = "[\\u0610-\\u061A\\u064B-\\u065F\\u06D6-\\u06DC\\u06DF-\\u06E8\\u06EA-\\u06ED\\u0670\\u0653\\u0654\\u06E5\\u06E6\\u0652]";
        return text.replaceAll(diacriticsAndSymbols, "").replace("ـ", "");
    }

    public static String transliterate(String arabicText) {
        StringBuilder transliteratedText = new StringBuilder();

        for (int i = 0; i < arabicText.length(); i++) {
            char currChar = arabicText.charAt(i);
            String latinEquivalent = arabicToLatinMap.getOrDefault(currChar, String.valueOf(currChar));

            // Handle Shadda by doubling the previous character if it's a letter
            if (currChar == 'ّ' && i > 0) {
                char prevChar = arabicText.charAt(i - 1);
                transliteratedText.append(arabicToLatinMap.getOrDefault(prevChar, String.valueOf(prevChar)));  // Double the previous letter
            } else {
                transliteratedText.append(latinEquivalent);
            }
        }

        return transliteratedText.toString();
    }

//    public static void main(String[] args) {
//
//        String arabicInput = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";
//        System.out.println("Transliterated Output: " + transliterate(arabicInput));
//    }
}
