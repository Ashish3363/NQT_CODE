public class rotateKelement {
    public static void rotate(int[] arr, int a) {
        int n = arr.length;
        a = a % n;
        int[] temp = new int[a]; 
         // Step 1: store first k elements
        for (int i = 0; i < a; i++) {
            temp[i] = arr[i];
        }
        // Step 2: shift remaining elements left
        for (int i = a; i < n; i++) {
            arr[i - a] = arr[i];
        }
        // Step 3: put temp elements at end
        for (int i = 0; i < a; i++) {
            arr[n - a + i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int a = 2;
        rotate(arr, a);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
