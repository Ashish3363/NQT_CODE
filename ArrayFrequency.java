import java.util.HashMap;
import java.util.Map;

public class ArrayFrequency {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 10, 15, 10, 5 };

        // Create a HashMap to store element counts
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Count the occurrences
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Print the elements and their frequency
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

}



// public class sample {
//     public static void example(int[] arr) {

//         int n = arr.length;
//         boolean[] counted = new boolean[n];
//         for (int i = 0; i < n; i++) {
//             if (counted[i]) {
//                 continue;
//             }
//             int count = 1;
//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] == arr[i]) {
//                     count++;
//                     counted[j] = true;
//                 }
//             }
//             System.out.println(arr[i] +" "+count);
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = { 1,1, 2, 3, 4 };
//         example(arr);
//     }
// }