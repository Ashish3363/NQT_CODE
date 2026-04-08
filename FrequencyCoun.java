public class FrequencyCoun {
    public static void count(String str) {
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            boolean visited = false;
            for (int j = 0; j < i; j++) {
                if (str.charAt(j) == str.charAt(i)) {
                    visited = true;
                    break;
                }
            }
            if (visited)
                continue;
            int count = 0;
            for (int k = 0; k < str.length(); k++) {
                if (str.charAt(k) == str.charAt(i)) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(str.charAt(i) + " " + count);
            }
        }
    }

    public static void main(String[] args) {
        String str = "bbacc";
        count(str);
    }
}




// public class Frequency {
//     public static void count(String str) {
//         str = str.toLowerCase();
//         int[] freq = new int[26];

//         // count frequency
//         for (int i = 0; i < str.length(); i++) {
//             char c = str.charAt(i);
//             freq[c - 'a']++;
//         }

//         // print only duplicates (count > 1)
//         for (int i = 0; i < 26; i++) {
//             if (freq[i] > 1) {
//                 char c = (char)(i + 'a');
//                 System.out.print(c + ": " + freq[i] + " ");
//             }
//         }
//     }

//     public static void main(String[] args) {
//         String str = "sinstriiintng";
//         count(str);
//     }
// }
