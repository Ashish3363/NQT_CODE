public class leapYear {
    public static boolean year(int n) {
        boolean a = false;
        if ((n % 4 == 0 && n % 100 != 0) || (n % 400 == 0)) {
            a = true;
        }
        return a;
    }

    public static void main(String[] args) {
        int a = 1990;
        System.out.println(year(a));
    }
}


// A year is a leap year if:
//  Either:
// It is divisible by 4 AND NOT divisible by 100
// OR
// It is divisible by 400
