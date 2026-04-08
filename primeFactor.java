import java.util.ArrayList;

public class primeFactor {
    public static void prime(int n){
        ArrayList<Integer> array=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(n%i==0){
                array.add(i);
            }
        }
        for(int i=0;i<array.size();i++){
            int num=array.get(i);
            int count=0;
            for(int j=1;j<=num;j++){
                if(num%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(num);
            }
        }
    }
    public static void main(String[] args) {
        int n=60;
        prime(n);
    }
}
