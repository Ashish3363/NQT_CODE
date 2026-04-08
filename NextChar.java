public class NextChar {
    public static String change(String str){
        String result ="";
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if(c=='z'){
                result=result+'a';
            }else{
                c++;
                // result=result+(char)(c+1);
                result=result+c;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String str = "abcdxyz";
        System.out.println(change(str));
    }
}
