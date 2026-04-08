// public class LCM {
//     public static void main(String[] args) {
//         int n = 9, m = 12;

//         // Step 1: Find GCD
//         int a = n, b = m;
//         while(b != 0){
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         int gcd = a;

//         // Step 2: Find LCM
//         int lcm = (n * m) / gcd;

//         System.out.println(lcm);
//     }
// }



public class LCM {
    public static void main(String[] args) {
        int n = 9, m = 12;
        int max = Math.max(n, m);

        while (true) {
            if (max % n == 0 && max % m == 0) {
                System.out.println(max);
                break;
            }
            max++;
        }
    }
}