import java.util.Arrays;

public class rearrangeArray {
    public static void rearrange(int[] arr){
        int n=arr.length;
        Arrays.sort(arr);
        int mid=n/2;
        int left=mid;
        int right=n-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        int [] arr={8,5,9,4,7,2};
        rearrange(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
