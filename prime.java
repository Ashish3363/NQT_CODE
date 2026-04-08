public class prime {
    public static boolean Prime(int a){
        boolean b=false;
        if(a<=1){
            return false;
        }
        int count=0;
        for(int i=1;i<=a;i++){
            if(a%i==0){
                count++;
            }
        }
        if(count==2){
            b=true;
        }

        return b;
    }
    public static void main(String[] args) {
        int a=-1;
        System.out.println(Prime(a));
    }
}
