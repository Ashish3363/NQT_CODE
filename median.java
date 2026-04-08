import java.util.Arrays;

public class median {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5,6 };
        double median = 0;
        int n = arr.length;
        Arrays.sort(arr);
        if (n % 2 != 0) {
            median = arr[n / 2]; // middle element
        } else {
            median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0; // average
        }
        System.out.println(median);
    }

}
