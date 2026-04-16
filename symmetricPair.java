public class symmetricPair {
    public static void pair(int[][] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            // for (int j = i + 1; j < n; j++) {
            // if (arr[i][1] == arr[j][0] && arr[j][1] == arr[i][0]) {
            // System.out.println("(" + arr[j][0] + "," + arr[j][1] + ")");
            // }
            // }
            for (int j = i + 1; j < n; j++) {

                int a = arr[i][0];
                int b = arr[i][1];

                int c = arr[j][0];
                int d = arr[j][1];

                if (b == c && d == a) {
                    System.out.println("(" + c + "," + d + ")");
                }
            }

        }
    }

    public static void main(String[] args) {
        int[][] arr = {
                { 1, 2 }, { 2, 1 }, { 3, 4 }, { 4, 5 }, { 5, 4 }
        };

        pair(arr);
    }
}

// public class symmetricPair {
// public static void pair(int[][] arr) {
// int n = arr.length;

// for (int i = 0; i < n; i++) {

// for (int j = i + 1; j < n; j++) {

// int a = arr[i][0];
// int b = arr[i][1];

// int c = arr[j][0];
// int d = arr[j][1];

// if (b == c && d == a) {
// System.out.println("(" + c + "," + d + ")");
// }
// }
// }
// }

// public static void main(String[] args) {
// int[][] arr = {
// { 1, 2 }, { 2, 1 }, { 3, 4 }, { 4, 5 }, { 5, 4 }
// };

// pair(arr);
// }
// }
