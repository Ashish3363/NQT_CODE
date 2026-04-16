public class counties {
    public static void matches(String[] a){
        int n=a.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(a[i].equals(a[j])){
                    continue;
                }else{
                    System.out.println(a[i]+":"+a[j]);
                }
            }
        }
    }


    public static void main(String[] args) {
        String[] a={"India", "Australia","Japan", "South_Korea", "North_Korea"};
        matches(a);
    }
}
