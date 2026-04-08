public class Palindrome_check {
    public static boolean check(String str){
        boolean result=true;
        int left=0;
        int right=str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                result=false;
                break;
            }
            left++;
            right--;
        }
        return result;
    }
    public static void main(String[] args) {
        String a="CABBA";
        System.out.println(check(a));
    }
}
