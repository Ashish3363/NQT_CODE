public class countVoelConsonantSpace {
    public static void  count(String str) {
        int vowel = 0;
        int consonant = 0;
        int space = 0;
        str = str.toLowerCase();
        int n = str.length();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowel++;
            }
            else if(ch >= 'a' && ch <= 'z'){
                consonant++;
            }
            else if(ch==' '){
                space++;
            }
        }
        System.out.println("Vowel = "+vowel);
        System.out.println("Consonant = "+consonant);
        System.out.println("Space = "+space);
    }
    public static void main(String[] args) {
        String str="Take u forward is Awesome";
        count(str);

    }
}
