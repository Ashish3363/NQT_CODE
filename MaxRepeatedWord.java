public class MaxRepeatedWord {
    public static String max(String str) {
        str = str.toLowerCase();
        String[] words = str.split(" ");
        int maxRepeat = 1;
        String result = "-1";
        for (String word : words) {
            int localMax = 0;
            for (int i = 0; i < word.length(); i++) {
                int count = 0;
                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == word.charAt(i)) {
                        count++;
                    }
                }
                if (count > localMax) {
                    localMax = count;
                }
            }
            if (localMax > maxRepeat) {
                maxRepeat = localMax;
                result = word;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String a = "abcdefghij google microsoft";
        System.out.println(max(a));
    }
}
