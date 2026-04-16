public class gpSeries {
    public static double GP(double a, double r, double n) { // a=1 , r=0.5 , n=3
        double sum = 0;
        double c = a;
        for (int i = 0; i < n; i++) {
            sum = sum + c;
            c = c * r;
        }

        return sum;
    }

    public static void main(String[] args) {
        double a = 1, r = 0.5, n = 3;
        System.out.println(GP(a, r, n));
    }
}
