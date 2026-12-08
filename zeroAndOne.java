// Given an array nums containing only 0s, 1s, and 2s. Sort nums in ascending order in-place.
// Example 1
// Input: nums = [2, 0, 2, 1, 1, 0]
// Output: [0, 0, 1, 1, 2, 2]
// Explanation: All 0s are placed first, followed by all 1s, and then all 2s.

import java.util.Arrays;

public class zeroAndOne {
    public static void sort(int[]a){
        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                if (a[i]>a[j]){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        
    }
    public static void main(String[]args){
        int [] nums={2, 0, 2, 1, 1, 0, -1};
        sort(nums);
        System.out.print(Arrays.toString(nums));
    }
}
