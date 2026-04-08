import java.util.Arrays;

public class AnagramCheck {
    public static boolean Check(String str1, String str2){
        boolean result=false;
        if(str1.length()!=str2.length()){
            result= false;
        }
        str1=str1.toLowerCase();
        str2=str2.toLowerCase();

        char[]a1=str1.toCharArray();
        char[]a2=str2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        if(Arrays.equals(a1, a2)){
            result= true;
        }
        return result;
    }
    public static void main(String[] args) {
        String a="CAT";
        String b="TAM";
        System.out.println(Check(a,b));
    }
}
