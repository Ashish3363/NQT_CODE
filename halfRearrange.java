import java.util.Arrays;

public class halfRearrange {
    public static void example(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        int mid=n/2;
        int [] result=new int[n];
        for(int i=0;i<mid;i++){
            result[i]=arr[i];
        }
        int index=mid;
        for(int j=n-1;j>=mid;j--){
            result[index]=arr[j];
            index++;
        }
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 1, 6, 5, 9};
         example(arr);
    }
}


// Input: [8 7 1 6 5 9]
// Output: [1 5 6 9 8 7]
