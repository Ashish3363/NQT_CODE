public class factorial {
    public static int sum(int n){
        int count=1;
        for(int i=1;i<=n;i++){
            count=count*i;
        }
        return count;
    }
    public static void main(String[] args) {
        int n=6;
        System.out.println(sum(n));
    }
}
