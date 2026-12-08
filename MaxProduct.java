// Given an integer array nums, return the maximum product of a non-empty contiguous subarray.
// A contiguous subarray contains consecutive elements from the original array.
// Return 0 when nums is empty.

// Example 1
// Input: nums = [2, 3, -2, 4]
// Output: 6
// Explanation: The subarray [2, 3] has product 2 × 3 = 6, which is the maximum product

public class MaxProduct {
    public static int product(int[]a){
        int product=Integer.MIN_VALUE;
        int total=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            total=1;
            for(int j=i;j<=i;j++){
                total=total*a[j];
            }if(total>product){
                product=total;
            }
        }
        return product;
    }
    public static void main(String[] args){
        int[] b={-2, 0, -1};
        System.out.println(product(b));
    }
}
