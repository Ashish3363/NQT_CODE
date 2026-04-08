public class subset {
    public static boolean isSubset(int[] arr1, int[] arr2) {
        for (int i = 0; i < arr1.length; i++) {
            boolean found = false;
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 3, 8, 5, 2 };
        int[] arr2 = { 2, 4, 3, 1, 7, 5, 15 };

        System.out.println(isSubset(arr1, arr2));
    }
}