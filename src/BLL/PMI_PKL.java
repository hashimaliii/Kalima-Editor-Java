package BLL;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.PageDTO;

public class PMI_PKL {

	private static double singleEventProbability(String content, String word) {
		content = TFIDF.normalizeText(content);
		word = TFIDF.normalizeText(word);
		return TFIDF.termFrequency(content, word);
	}

	private static double jointProbabilityOf2EventsOccuringTogether(String content, String word1, String word2) {
		content = TFIDF.normalizeText(content);
		word1 = TFIDF.normalizeText(word1);
		word2 = TFIDF.normalizeText(word2);
		long count = 0;
		String[] allWords = content.split("[ .]");
		for (int i = 0; i < allWords.length - 1; i++) {
			if (allWords[i].equalsIgnoreCase(word1) && allWords[i + 1].equalsIgnoreCase(word2)) {
				count++;
			}
		}
		return ((double) count) / (allWords.length - 1);
	}

	public static double[] calculatePMI_PKL(String content, String word1, String word2) {
		// return double[0] pmi, double[1] pkl
		double event1 = singleEventProbability(content, word1);
		double event2 = singleEventProbability(content, word2);
		double jointEvent = jointProbabilityOf2EventsOccuringTogether(content, word1, word2);
		if (event1 == 0 || event2 == 0 || jointEvent == 0) {
			double[] result = { 0, 0 };
			return result;
		}
		double r = Math.log(jointEvent / (event1 * event2)) / Math.log(2);
		double[] result = { r, r * jointEvent };
		return result;
	}

	public static Map<String, Map<String, double[]>> getPairWiseFrequency(String content) {
		content = content.toLowerCase();
		Map<String, Map<String, double[]>> frequency = new HashMap<>();
		String[] allWords = content.split("[ .]");
		for (int i = 0; i < allWords.length - 1; i++) {
			frequency.putIfAbsent(allWords[i], new HashMap<>());
			frequency.get(allWords[i]).putIfAbsent(allWords[i + 1],
					calculatePMI_PKL(content, allWords[i], allWords[i + 1]));
		}
		return frequency;
	}

	// return (key: word1, value: (key: word2, value [pmi, pkl]))
	public static Map<String, Map<String, double[]>> getPairWisePMIPKL(PageDTO page) {
		String content = page.getContent();
		return getPairWiseFrequency(content);
	}

	// return (key: word1, value: (key: word2, value [pmi, pkl]))
	public static Map<String, Map<String, double[]>> getPairWisePMIPKL(List<PageDTO> page) {
		String content = "";
		for (PageDTO p : page) {
			content += p.getContent();
		}
		return getPairWiseFrequency(content);
	}

//    public static void main(String[] args) {
//        String content = "في قرية صغيرة تقع بين التلال المتدحرجة، عاش قط فضولي ومغامر يُدعى لونا. على عكس القطط الأخرى التي تفضل النوم تحت أشعة الشمس، قضى لونا أيامه في استكشاف الزوايا المخفية للقرية وما وراءها."
//        		+ "في صباح ضبابي، اكتشف لونا طريقًا لم يره من قبل. قاده الطريق عبر غابة كثيفة، حيث بالكاد تخترق أشعة الشمس الغطاء النباتي الكثيف. ارتعشت شوارب لونا من الإثارة وهو يتوغل أعمق. تعثر على شجرة بلوط قديمة، جذعها مزين بنقوش غريبة تبدو وكأنها تحكي قصة من زمن بعيد."
//        		+ "مفتونًا، تسلق لونا الشجرة، ولدهشته، وجد مفتاحًا صغيرًا لامعًا محشورًا في اللحاء. أخذ المفتاح وواصل رحلته، وعقله مليء بالأسئلة. بينما كان يتجول، التقى ببومة حكيمة قديمة جاثمة على غصن."
//        		+ "\"آه، لونا\"، هتفت البومة بهدوء، \"لقد وجدت مفتاح الحديقة المسحورة. اتبع الجدول إلى الفناء، وهناك ستجد بوابة مخفية. استخدم المفتاح بحكمة.\""
//        		+ "شكر لونا البومة وسارع نحو الجدول. تبعه حتى وصل إلى فناء جميل، مضاء بتوهج ذهبي. هناك، خلف ستارة من اللبلاب، كانت البوابة المخفية. بقلب ينبض بسرعة، أدخل لونا المفتاح وأداره."
//        		+ "انفتحت البوابة بصوت صرير، كاشفة عن حديقة خضراء مليئة بالزهور الزاهية، والنوافير المتلألئة، والمخلوقات السحرية. اتسعت عيون لونا دهشة وهو يخطو إلى الداخل، مدركًا أنه اكتشف مكانًا حيث تتداخل الأحلام والواقع"
//        		+ "منذ ذلك اليوم، زار لونا الحديقة المسحورة كثيرًا، ليجد الفرح والسلام في حضنها السحري. شارك سره فقط مع أذكى أصدقائه، لضمان بقاء الحديقة ملاذًا لأولئك الذين يؤمنون حقًا بسحر الفضول والمغامرة.";
//        Map<String, Map<String, double[]>> frequency = getPairWiseFrequency(content);
//
//        for (String word1 : frequency.keySet()) {
//            for (String word2 : frequency.get(word1).keySet()) {
//                System.out.println("Pair (" + word1 + ", " + word2 + ") PMI: " + frequency.get(word1).get(word2)[0] + "  PKL: " + frequency.get(word1).get(word2)[1]);
//            }
//        }
//    }
}