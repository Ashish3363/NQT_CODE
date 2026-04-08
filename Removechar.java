public class Removechar {
    public static String remove(String s1, String s2){
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        String result="";
        for(int i=0;i<s1.length();i++){
            int count=0;
            for(int j=0;j<s2.length();j++){
                if(s2.charAt(j)==s1.charAt(i)){
                    count++;
                }
            }
            if(count==0){   // only add if character is not present
                result=result+s1.charAt(i);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String s1="abcdef";
        String s2="cefz";
        System.out.println(remove(s1, s2));
    }
}
