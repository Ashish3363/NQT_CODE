public class harshad {
    public static boolean number(int n){
        int a=n;
        int sum=0;
        while(a>0){
            int digit=a%10;
            sum=sum+digit;
            a=a/10;
        }
        if(n%sum==0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int a=379;
        System.out.println(number(a));
    }
}
