public class findIndex {
    public static int index(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (s1.charAt(i+j) != s2.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String str1 = "takeuforward";
        String str2 = "forward";

        System.out.println(index(str1, str2)); // 5
    }
}
