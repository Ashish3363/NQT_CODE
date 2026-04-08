import java.util.HashMap;
import java.util.Map;

public class CharFrequency {
    public static void main(String[] args) {
        String str = "takeuforward";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "" + entry.getValue());
        }
    }
}



// public class CharFrequency {
//     public static void main(String[] args) {
//         String str = "takeuforward";

//         int[] freq = new int[256]; // ASCII size

//         // Count frequency of each character
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             freq[ch]++;
//         }

//         // Print frequency (only characters present in string)
//         for (int i = 0; i < 256; i++) {
//             if (freq[i] > 0) {
//                 System.out.println((char) i + "" + freq[i]);
//             }
//         }
//     }
// }