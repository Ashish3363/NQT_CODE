public class maxPalindrome {
    public static void palindrome(int a, int b){
        for(int i=a;i<=b;i++){
            int original=i;
            int num=original;
            int reverse=0;
            while (num>0) {
                int digit=num%10;
                reverse=reverse*10+digit;
                num=num/10;
            }
            if(original==reverse){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        int a=10,b=5000;
        palindrome(a,b);
    }
}
