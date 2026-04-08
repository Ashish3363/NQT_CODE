public class BinarySearch {
    public static int search(int[] arr, int key){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==key){
                return mid;
            }else if(key>arr[mid]){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int [] arr={1, 3, 5, 7, 9, 11};
        int key=11;
        int result=search(arr, key);
        System.out.println(result);
    }
}
