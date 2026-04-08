public class secondsmallest {
    public static int second(int[]a){
        int smallest=Integer.MAX_VALUE;
        int secondsmallest=Integer.MAX_VALUE;
        int n=a.length;
        if(n<2){
            System.out.println("Length of an array should be more than 1");
        }else{
            for(int i=0;i<n;i++){
                if(a[i]<smallest){
                    secondsmallest=smallest;
                    smallest=a[i];
                }else if(a[i]<secondsmallest && a[i]!=smallest){
                    secondsmallest=a[i];
                }
            }
        }
        return secondsmallest;
    }
    public static void main(String[] args){
        int[] a={1,6,9,5};
        System.out.println(second(a));
    }
}
