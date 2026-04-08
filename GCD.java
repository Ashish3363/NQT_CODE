import java.util.ArrayList;

public class GCD {
    public static int greatest(int n, int m) {
        ArrayList<Integer> n1 = new ArrayList<>();
        ArrayList<Integer> m1 = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                n1.add(i);
            }
        }
        for (int i = 1; i <= m; i++) {
            if (m % i == 0) {
                m1.add(i);
            }
        }
        int gcd = 1;
        for (int i = 0; i < n1.size(); i++) {
            for (int j = 0; j < m1.size(); j++) {
                if (n1.get(i).equals(m1.get(j))) {
                    gcd = n1.get(i);
                }
            }
        }
        return gcd;

    }

    public static void main(String[] args) {
        int n = 20, m = 15;
        System.out.println(greatest(n, m));
    }
}
