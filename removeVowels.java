public class removeVowels {
    public static void remove(String str) {
        String a = str.toLowerCase();
        String result = "";
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
                result = result + ch;
            }
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        String a = "Take you Forward";
        remove(a);
    }
}
