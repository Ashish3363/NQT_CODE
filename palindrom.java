public class palindrom {
    public static boolean palindrome(int num) {
        int original = num;
        int reverse = 0;
        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        if (original == reverse) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 4554;
        System.out.println(palindrome(n));
    }
}
