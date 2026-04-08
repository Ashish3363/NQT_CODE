public class changeCase {
    public static String change(String str){
        String result="";
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if(c>='a' && c<='z'){
                result=result+(char)(c-32);
            }else if(c>='A' && c<='Z'){
                result=result+(char)(c+32);
            }else{
                result=result+c;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String a="take u forward IS Awesome";
        System.out.println(change(a));
    }
}

// Use ASCII values
// 'a' - 'z' → 97–122
// 'A' - 'Z' → 65–90
// Difference = 32
