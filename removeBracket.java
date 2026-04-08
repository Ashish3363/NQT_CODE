public class removeBracket {
     public static void remove(String str){
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!='(' && ch!=')')
            result=result+ch;
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        String str="a+((b-c)+d)";
        remove(str);
    }
}
