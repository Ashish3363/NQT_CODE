public class FractionAdd {
    public static void main(String[] args) {
        int n1 = 3, d1 = 4;
        int n2 = 1, d2 = 7;

        int numerator = (n1 * d2) + (d1 * n2);
        int denominator = d1 * d2;

        System.out.println("Numerator = " + numerator);
        System.out.println("Denominator = " + denominator);
    }
}