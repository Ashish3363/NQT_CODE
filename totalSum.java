public class totalSum {
    public static int sum(int[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            count=count+arr[i];
        }
        return count;
    }
    public static void main(String[] args){
        int[] arr={8,6,5,4,8};
        System.out.println(sum(arr));
    }
}
