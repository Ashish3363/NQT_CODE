public class removeSpace {
    public static void remove(String str){
        String a=str;
        String result="";
        for(int i=0;i<a.length();i++){
            char b=a.charAt(i);
            if(b!=' '){
                result=result+b;
            }
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        String a="take U forward";
        remove(a);
    }
}
