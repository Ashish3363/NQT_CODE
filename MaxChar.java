public class MaxChar {
    public static void Max(String str) {
        str=str.toLowerCase();
        int max = 0;
        char c = ' ';
        for (int i = 0; i < str.length(); i++) {
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == str.charAt(i)) {
                    count++;
                }
            }
            if (count > max) {
                max = count;
                c = str.charAt(i);
            }
        }
        System.out.println(c);
    }
    public static void main(String[] args) {
        String a="Ashiah";
        Max(a);
    }
}
