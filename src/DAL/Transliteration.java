package DAL;

import java.util.HashMap;
import java.util.Map;

public class Transliteration {
    
    private static final Map<Character, String> arabicToLatinMap = new HashMap<>();

    static {

        arabicToLatinMap.put('ا', "aa"); // "a" as in dad
        arabicToLatinMap.put('ب', "b");
        arabicToLatinMap.put('ت', "t");
        arabicToLatinMap.put('ث', "th"); // as in "think"
        arabicToLatinMap.put('ج', "j");
        arabicToLatinMap.put('ح', "H"); // aspirated h
        arabicToLatinMap.put('خ', "kh");
        arabicToLatinMap.put('د', "d");
        arabicToLatinMap.put('ذ', "dh"); // as in "this"
        arabicToLatinMap.put('ر', "r");
        arabicToLatinMap.put('ز', "z");
        arabicToLatinMap.put('س', "s");
        arabicToLatinMap.put('ش', "sh");
        arabicToLatinMap.put('ص', "S"); // "S" but darkens the "a"
        arabicToLatinMap.put('ض', "D"); // "D" but darkens the "a"
        arabicToLatinMap.put('ط', "T"); // "T" but darkens the "a"
        arabicToLatinMap.put('ظ', "DH"); // "DH" darkens the "a"
        arabicToLatinMap.put('ع', "a");
        arabicToLatinMap.put('غ', "gh"); // no equivalent
        arabicToLatinMap.put('ف', "f");
        arabicToLatinMap.put('ق', "q"); // no equivalent
        arabicToLatinMap.put('ك', "k");
        arabicToLatinMap.put('ل', "l");
        arabicToLatinMap.put('م', "m");
        arabicToLatinMap.put('ن', "n");
        arabicToLatinMap.put('ه', "h");
        arabicToLatinMap.put('و', "w"); // or "uu" or "aw"
        arabicToLatinMap.put('ي', "y"); // or "ii"
        arabicToLatinMap.put('ء', "'"); // apostrophe for hamza
        // Short vowels
        arabicToLatinMap.put('َ', "a"); // fatha
        arabicToLatinMap.put('ُ', "u"); // damma
        arabicToLatinMap.put('ِ', "i"); // kasra
        
    }
    
    private static String removeDiacritics(String text) {
    	
    	String diacriticsAndSymbols = "[\\u0610-\\u061A\\u064B-\\u065F\\u06D6-\\u06DC\\u06DF-\\u06E8\\u06EA-\\u06ED\\u0670\\u0653\\u0654\\u06E5\\u06E6\\u0652]";
        return text.replaceAll(diacriticsAndSymbols, "").replace("ـ", "");
    }

    public static String transliterate(String arabicText) {

        arabicText = removeDiacritics(arabicText);
        StringBuilder transliteratedText = new StringBuilder();

        for (char ch : arabicText.toCharArray()) {
            String latinEquivalent = arabicToLatinMap.getOrDefault(ch, String.valueOf(ch));
            transliteratedText.append(latinEquivalent);
        }

        return transliteratedText.toString();
    }
//    public static void main(String[] args) {
//        // Example Arabic text input
//        String arabicInput = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";  // Replace this with your input
//
//        // Perform transliteration
//        String transliteratedOutput = transliterate(arabicInput);
//
//        // Print the result
//        System.out.println("Transliterated Output: " + transliteratedOutput);
//    }
}
