import java.util.Arrays;

public class StringSort {
    public static String Sort(String str) {
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
    public static void main(String[] args) {
        String a="abdc";
        System.out.println(Sort(a));
    }
}


// Approach
// Convert string → char array
// Sort the array
// Convert back → string