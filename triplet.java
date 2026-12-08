// In Three Sum, we are given an integer array nums.
// We need to find all unique triplets such that the sum of the three values is equal to 0.
// The three elements must come from three different indices. This means the same element cannot be used more than once in a triplet.
// The answer should not contain duplicate triplets.

// Example 1
// Input: nums = [-1, 0, 1, 2, -1, -1]
// Output: [[-1, -1, 2], [-1, 0, 1]]
// Explanation: The triplets [-1, -1, 2] and [-1, 0, 1] have a sum equal to 0. These are the only unique triplets that satisfy the condition.

// Example 2
// Input: nums = [0, 1, 1]
// Output: []
// Explanation: No triplet exists whose sum is equal to 0.

// import java.util.*;

// public class triplet {
//     public static List<List<Integer>> triplett(int[] a){
//         List<List<Integer>> result=new ArrayList<>();
//         Arrays.sort(a);
//         for(int i=0;i<a.length-1;i++){
//             int left=i+1;
//             int right=a.length-1;
//             if((a[i]+a[left]+a[right]==0)){
//                 result.add(Arrays.asList(a[i],a[left],a[right]));
//             }else{
//                 left++;
//                 right--;
//             }
//         }
//         return result;
//     }
//     public static void main(String[] args){
//         int []a={-1, 0, 1, 2, -1, -1};
//         System.out.println(triplett(a));
//     }
// }

import java.util.*;

public class triplet {
    public static List<List<Integer>> triplett(int[] a) {
        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(a);
        for (int i = 0; i < a.length - 2; i++) {
            int left = i + 1;
            int right = a.length - 1;
            while (left < right) {
                int sum = a[i] + a[left] + a[right];
                if (sum == 0) {
                    result.add(Arrays.asList(a[i], a[left], a[right]));
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return new ArrayList<>(result);
    }
    public static void main(String[] args) {
        int[] a = {-1, 0, 1, 2, -1, -1};
        System.out.println(triplett(a));
    }
}