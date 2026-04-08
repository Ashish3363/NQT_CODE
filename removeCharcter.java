public class removeCharcter {
    public static void remove(String str){
        String a=str;
        String result="";
        for(int i=0;i<a.length();i++){
            char b=a.charAt(i);
            if(b!='!' && b!='@' && b!='#' && b!='$' && b!='%' && b!='^' && b!='&' && b!='*' && b!='(' && b!=')' ){
                result=result+b;
            }
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        String a="take12% *&u ^$#forward";
        remove(a);
    }
}



// public class RemoveCharacter {
//     public static void remove(String str){
//         String result = "";

//         for(int i = 0; i < str.length(); i++){
//             char ch = str.charAt(i);

//             // check manually using ASCII ranges
//             if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
//                 result = result + ch;
//             }
//         }

//         System.out.println(result);
//     }

//     public static void main(String[] args) {
//         String a = "take12% *&u ^$#forward";
//         remove(a);
//     }
// }