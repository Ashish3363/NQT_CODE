// Given an integer array nums, return the maximum possible sum of a non-empty contiguous subarray.
// A contiguous subarray contains consecutive elements from the original array.
// Return 0 when nums is empty.

// Example 1
// Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
// Output: 6
// Explanation: The subarray [4, -1, 2, 1] has the maximum sum 6.

public class Kadane {
    public static int Max(int[] a) {
        if (a.length == 0) {
            return 0;
        }
        int max = Integer.MIN_VALUE;
        int total = 0;
        for (int i = 0; i < a.length; i++) {
            total=0;
            for (int j = i; j < a.length; j++) {
                total = total + a[j];
                if (total > max) {
                    max = total;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] a = { -5, -2, -8, -1};
        System.out.println(Max(a));
    }
}
