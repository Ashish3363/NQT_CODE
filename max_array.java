class max_array {
    public static int maxProduct(int[] arr) {
        int n = arr.length;
        if (n == 1)
            return arr[0];
        int product = 1;
        int countNeg = 0;
        int countZero = 0;
        int maxNeg = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                countZero++;
                continue;
            }

            if (arr[i] < 0) {
                countNeg++;
                maxNeg = Math.max(maxNeg, arr[i]); // closest to zero
            }
            product = product * arr[i];
        }

        // if all elements are zero
        if (countZero == arr.length) {
            return 0;
        }

        // if odd number of negatives, remove one
        if (countNeg % 2 != 0) {
            product = product / maxNeg;
        }

        return product;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 0 };
        System.out.println(maxProduct(arr));
    }
}