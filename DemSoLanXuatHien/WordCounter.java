package DemSoLanXuatHien;

import java.util.Map;
import java.util.TreeMap;

public class WordCounter {
    public static void main(String[] args) {
        String text = "Học lập trình Java là để đi làm Java là một ngôn ngữ rất hay";

        Map<String, Integer> wordMap = new TreeMap<>();

        String[] words = text.toLowerCase().split("\\s+");

        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z0-9áàảãạâấầẩẫậăắằẳẵặéèẻẽẹêếềểễệíìỉĩịóòỏõọôốồổỗộơớờởỡợúùủũụưứừửữựýỳỷỹỵđ]", "");

            if (word.isEmpty()) continue;

            if (wordMap.containsKey(word)) {
                int count = wordMap.get(word);
                wordMap.put(word, count + 1);
            } else {
                wordMap.put(word, 1);
            }
        }

        System.out.println("Danh sách các từ và số lần xuất hiện (đã sắp xếp):");
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
