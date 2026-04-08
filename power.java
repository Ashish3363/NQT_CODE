public class power {
    public static int pow(int x, int n){
        int sum=1;
        for(int i=0;i<n;i++){
            sum=sum*x;
        }
        return sum;
    }
    public static void main(String[] args) {
        int x= 21;
        int n=2;
        System.out.println(pow(x, n));
    }
}
