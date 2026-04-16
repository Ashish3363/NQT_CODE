import java.util.Arrays;

public class median {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5,6 };
        double median = 0;
        int n = arr.length;
        Arrays.sort(arr);
        // Odd length → middle element
        if (n % 2 != 0) {
            // Even length → average of two middle elements
            median = arr[n / 2]; // middle element
        } else {
            median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0; // average
        }
        System.out.println(median);
    }

}


// Median: 6.0   // for {8,7,1,6,5,9} → sorted: [1,5,6,7,8,9], middle: (6+7)/2 = 6.5
// Median: 3.0   // for {3,1,2,5,4} → sorted: [1,2,3,4,5], middle: 3