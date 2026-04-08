public class maxminDigit {
    public static void maxmin(int n){
        int max=0;  //int max = Integer.MIN_VALUE;
        int min=9;  //int min = Integer.MAX_VALUE;
        while(n>0){
            int digit=n%10;
            if(digit>max){
                max=digit;
            }
            if(digit<min){
                min=digit;
            }
            n=n/10;
        }
        System.out.println("Max=" + max+", Min=" + min);
       
    }
    public static void main(String[] args) {
        int n=2746;
        maxmin(n);
    }
}
