public class equillibrium{
    public static int index(int[] arr){
        int total=0;
        for(int i=0;i<arr.length;i++){
            total=total+arr[i];
        }
        int leftSum=0;
        for(int j=0;j<arr.length;j++){
            int rightSum=total-(leftSum+arr[j]);
            if(leftSum==rightSum){
                return j;
            }
            leftSum=leftSum+arr[j];
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr={2, 3, -1, 8, 4};
        System.out.println(index(arr));
    }
}