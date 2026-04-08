public class Perfect {
    public static boolean perfect(int a){
        boolean b=false;
        int sum=0;
        for(int i=1;i<=a;i++){
            if(a%i==0){
                sum=sum+i;
            }
            if(sum==a){
                b=true;
            }
        }
        return b;
    }
    public static void main(String[] args) {
        int a=15;
        System.out.println(perfect(a));
    }
}
