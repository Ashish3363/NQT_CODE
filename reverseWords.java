public class reverseWords {
    public static String reverse(String a){
        String []b =a.split(" ");
        String result="";
        for(int i=b.length-1;i>=0;i--){
            result=result+b[i]+" ";
        }
        return result;
    }
    public static void main(String[] args) {
        String a="Hi i am Ashish";
        System.out.println(reverse(a));
    }
}


//  a.split("");=['h','e']
//  a.split(" ");=['he']