public class removeDuplicate {
    public static int removeDup(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return 0;
        } else {
            int i = 0;
            for (int j = 1; j < n; j++) {
                if (arr[j] == arr[i]) {
                    // duplicate element → do nothing
                } else {
                    // new unique element found
                    i = i + 1;
                    arr[i] = arr[j];
                }
            }
            return i + 1;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 2, 2, 3, 3 };
        int k = removeDup(arr);

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

// output 1 2 3