public class strong {
    public static boolean Strong(int n){
        int num=n;
        int a=n;
        int count=0;
        while(a>0){
            int digit=a%10;
            int sum=1;
            for(int i=1;i<=digit;i++){
                sum=sum*i;
            }
            count=count+sum;
            a=a/10;
        }
        if(num==count){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int a=26;
        System.out.println(Strong(a));
    }
}
