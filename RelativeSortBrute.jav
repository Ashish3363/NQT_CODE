import java.util.*;

public class RelativeSortBrute {
    public static void sort(int[] arr1, int[] arr2){
        int n = arr1.length;
        boolean[] visited = new boolean[n];

        List<Integer> result = new ArrayList<>();

        // Step 1: Follow arr2 order
        for(int i = 0; i < arr2.length; i++){
            for(int j = 0; j < n; j++){
                if(arr1[j] == arr2[i] && !visited[j]){
                    result.add(arr1[j]);
                    visited[j] = true;
                }
            }
        }

        // Step 2: Collect remaining elements
        List<Integer> remaining = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(!visited[i]){
                remaining.add(arr1[i]);
            }
        }

        // Step 3: Sort remaining
        Collections.sort(remaining);

        // Step 4: Add remaining
        result.addAll(remaining);

        // Step 5: Copy back to arr1
        for(int i = 0; i < n; i++){
            arr1[i] = result.get(i);
        }
    }

    public static void main(String[] args){
        int[] arr1 = {2,1,2,5,7,1,9,3,6,8,8};
        int[] arr2 = {2,1,8,3};

        sort(arr1, arr2);

        for(int num : arr1){
            System.out.print(num + " ");
        }
    }
}