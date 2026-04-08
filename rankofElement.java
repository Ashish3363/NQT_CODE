public class rankofElement {
    public static int[] rank(int[] arr){
        int n=arr.length;
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[j]<arr[i]){
                    count++;
                }
            }
            a[i]=count+1;
        }
        return a;
    }
    public static void main(String[] args){
        int []b={20, 15, 26, 2, 98, 6};
        int[]result=rank(b);
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]+" ");
        }
    }
}
