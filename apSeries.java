public class apSeries {
    // public static int count(int n, int a, int d) { // n = 4(frequency), a =
    // 2(starting), d = 2(jump)
    // int count = 0;
    // for (int i = 0; i < n; i++) {
    // count = count + a + i * d;
    // }
    // return count;
    // }

    public static int sumAP(int n, int a, int d) { // n = 4(frequency), a = 2(starting), d = 2(jump)
        int sum = 0;
        int term = a;
        int count = 0;

        while (count < n) {
            sum = sum + term;
            term = term + d;
            count++;
        }

        return sum;
    }
    
    public static void main(String[] args) {
        int n=4,a=2,d=2;
        System.out.println(sumAP(n, a, d));
    }
}
