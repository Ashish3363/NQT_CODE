public class CapitalizeWord {
    public static void capital(String str){
        StringBuilder result=new StringBuilder();
        int n=str.length();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            if(ch==' '){
                result.append(ch);
                continue;
            }
            if(i==0 || str.charAt(i-1)==' '){
                ch=Character.toUpperCase(ch);
            }
            if(i==(n-1) || str.charAt(i+1)==' '){
                ch=Character.toUpperCase(ch);
            }
            result.append(ch);
        }
        System.out.println(result.toString());
    }   
    public static void main(String[] args) {
        String str = "take u forward is awesome";
        capital(str);
    }
}
public class CapitalizeWord {
    public static void capital(String str){
        char[] arr = str.toCharArray();
        int n = arr.length;

        for(int i = 0; i < n; i++){

            if(arr[i] == ' ')
                continue;

            if(i == 0 || arr[i-1] == ' ')
                arr[i] = Character.toUpperCase(arr[i]);

            if(i == n-1 || arr[i+1] == ' ')
                arr[i] = Character.toUpperCase(arr[i]);
        }

        System.out.println(new String(arr));
    }

    public static void main(String[] args) {
        String str = "take u forward is awesome";
        capital(str);
    }
}