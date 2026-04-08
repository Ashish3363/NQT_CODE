public class fabionnaci {
    public static void fab(int n){
        int a=0; 
        int b=1;
        for(int i=0;i<n;i++){
            System.out.println(a);
            int next=a+b;
            a=b;
            b=next;
        }

    }
    public static void main(String[] args) {
        int n=7;
        fab(n);
    }
}
