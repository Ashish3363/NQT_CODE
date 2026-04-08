public class primeSum {
    public static boolean Prime_Sum(int n){
        boolean found=false;
        for(int i=2;i<=n/2;i++){
            int count1=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count1++;
                }
            }
            int num=n-i;
            int count2=0;
            for(int j=1;j<=num;j++){
                if(num%j==0){
                    count2++;
                }
            }
            if(count1==2 && count2==2){
                found=true;
            }
        }
        return found;
    }
    public static void main(String[] args) {
        int a=74;
        System.out.println(Prime_Sum(a));
    }
}
