public class NonRepeating {
    public static void non(String str){
        int n=str.length();
        str=str.toLowerCase();
        for(int i=0;i<n;i++){
            char c=str.charAt(i);
            int count=0;
            for(int j=0;j<n;j++){
                char d=str.charAt(j);
                if(c==d){
                    count++;
                }
            }
            if(count==1){
                System.out.println(c);
            }

        }
    }
    public static void main(String[] args) {
        String a="abac";
        non(a);
    }
}
