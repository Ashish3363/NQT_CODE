public class replace0_and_1 {
    public static void number(int n) {
        int temp = n;
        int digits = 0;

        // count digits
        while(temp > 0){
            digits++;
            temp = temp / 10;
        }

        int[] a = new int[digits];
        int index = 0;

        // store digits (replace 0 with 1)
        while(n > 0){
            int digit = n % 10;
            if(digit == 0){
                a[index] = 1;
            } else {
                a[index] = digit;
            }
            index++;
            n = n / 10;
        }
        // print in correct order
        for(int i = index - 1; i >= 0; i--){
            System.out.print(a[i]);
        }
    }

    public static void main(String[] args) {
        int a = 102003;
        number(a);
    }
}


// public class replace0_and_1 {
//     public static void main(String[] args) {
//         int n = 102003;
//         int result = 0, place = 1;

//         while(n > 0){
//             int digit = n % 10;

//             if(digit == 0) digit = 1;

//             result = result + digit * place;
//             place = place * 10;
//             n = n / 10;
//         }

//         System.out.println(result);
//     }
// }