public class automorphic {
    public static boolean auto(int n) {
        int sum = n * n;
        while (n > 0) {
            if (n % 10 != sum % 10) {
                return false;
            }
            n = n / 10;
            sum = sum / 10;
        }
        return true;
    }
    public static void main(String[] args) {
        int n=22;
        System.out.println(auto(n));
    }
}
