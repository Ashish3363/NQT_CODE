public class average {
    public static void main(String[] args){
        int [] arr={1,2,1,1,5,1};
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            count=count+arr[i];
        }
        double average=(double)count/n;
        System.out.println(average);
    }
}
