public class Removedup {
    public static String rem(String str) {
        str=str.toLowerCase();
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            boolean visited = false;
            for (int j = 0; j < i; j++) {
                if (str.charAt(j) == str.charAt(i)) {
                    visited = true;
                    break;
                }
            }
            if (!visited) {
                result = result + str.charAt(i);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String a = "Bacba";
        System.out.println(rem(a));
    }
}
