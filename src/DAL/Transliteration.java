package DAL;

import java.util.HashMap;
import java.util.Map;

public class Transliteration {
    
    private static final Map<Character, String> arabicToLatinMap = new HashMap<>();

    static {

        arabicToLatinMap.put('ا', "a");
        arabicToLatinMap.put('ب', "b");
        arabicToLatinMap.put('ت', "t");
        arabicToLatinMap.put('ث', "th");
        arabicToLatinMap.put('ج', "j");
        arabicToLatinMap.put('ح', "h");
        arabicToLatinMap.put('خ', "kh");
        arabicToLatinMap.put('د', "d");
        arabicToLatinMap.put('ذ', "dh");
        arabicToLatinMap.put('ر', "r");
        arabicToLatinMap.put('ز', "z");
        arabicToLatinMap.put('س', "s");
        arabicToLatinMap.put('ش', "sh");
        arabicToLatinMap.put('ص', "s");
        arabicToLatinMap.put('ض', "d");
        arabicToLatinMap.put('ط', "t");
        arabicToLatinMap.put('ظ', "dh");
        arabicToLatinMap.put('ع', "a");
        arabicToLatinMap.put('غ', "gh");
        arabicToLatinMap.put('ف', "f");
        arabicToLatinMap.put('ق', "q");
        arabicToLatinMap.put('ك', "k");
        arabicToLatinMap.put('ل', "l");
        arabicToLatinMap.put('م', "m");
        arabicToLatinMap.put('ن', "n");
        arabicToLatinMap.put('ه', "h");
        arabicToLatinMap.put('و', "w");
        arabicToLatinMap.put('ي', "y");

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
}
