public class frequencySort {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 2, 4, 3, 1, 2 };
        int n=arr.length;
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            if(visited[i]){
                continue;
            }
            int count=1;
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    visited[j]=true;
                    count++;
                }
            }
            for(int k=0;k<count;k++){
                System.out.println(arr[i]+" ");
            }
        }
    }
}





// public class FrequencySortOptimal {
//     public static void main(String[] args) {

//         int[] arr = {1,2,3,2,4,3,1,2};

//         // Step 1: Count frequency
//         HashMap<Integer, Integer> map = new HashMap<>();

//         for(int num : arr){
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         // Step 2: Convert int[] to Integer[]
//         Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);

//         // Step 3: Sort
//         Arrays.sort(nums, (a, b) -> {

//             // If frequency different → higher first
//             if(map.get(a) != map.get(b)){
//                 return map.get(b) - map.get(a);
//             }

//             // If same frequency → smaller value first
//             return a - b;
//         });

//         // Step 4: Print result
//         for(int num : nums){
//             System.out.print(num + " ");
//         }
//     }
// }