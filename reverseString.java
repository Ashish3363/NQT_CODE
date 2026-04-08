public class reverseString {
    public static void reverse(String str){
        String result="";
        int a=str.length();
        for(int i=a-1;i>=0;i--){
            char ch=str.charAt(i);
            result=result+ch;
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        String str="hello how are you";
        reverse(str);
    }
}
