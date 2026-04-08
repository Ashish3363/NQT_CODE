public class extractnumber {
    public static void extract(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '1' || c == '2' || c == '3' || c == '4' || c == '5' || c == '6' || c == '7' || c == '8' || c == '9'
                    || c == '0') {
                result = result + c;
            }
        }
        System.out.println(result);
        int a=Integer.parseInt(result);
        int sum=0;
        while(a>0){
            int digit=a%10;
            sum=sum+digit;
            a=a/10;
        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        String str = "1xyz2345";
        extract(str);
    }
}
