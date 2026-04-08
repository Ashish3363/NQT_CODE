public class permutation {
    public static int seating(int a, int b) {
        int n = 1;
        for (int i = 1; i <= a; i++) {
            n = n * i;
        }
        int m = 1;
        for (int i = 1; i <= (a - b); i++) {
            m = m * i;
        }
        int sum = n / m;
        return sum;
    }

    public static void main(String[] args) {
        int a = 6, b = 4;
        System.out.println(seating(a, b));
    }
}
