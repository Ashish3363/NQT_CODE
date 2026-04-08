public class secondLargest {
    public static int second(int[]a){
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        int n=a.length;
        if(n<2){
            System.out.println("Length of an array should be more than 1");
        }else{
            for(int i=0;i<n;i++){
                if(a[i]>largest){
                    secondlargest=largest;
                    largest=a[i];
                }else if(a[i]>secondlargest && a[i]!=largest){
                    secondlargest=a[i];
                }
            }
        }
        return secondlargest;
    }
    public static void main(String[] args){
        int[] a={1,6,9,5};
        System.out.println(second(a));
    }
}
