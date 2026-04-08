public class sum_of_digit_of_number {
    public static int number1(int n) {
        while(n >= 10){   // repeat until single digit
            int sum = 0;
            while(n > 0){
                int digit = n % 10;
                sum = sum + digit;
                n = n / 10;
            }
            n = sum;  // update n
        }
        return n;
    }
    public static void main(String[] args) {
        int num = 529;
        System.out.println(number1(num));
    }
}
