public class rotateRight {
    public static void rotate(int[] arr, int a){
        int n=arr.length;
        a=a%n;
        int[] temp=new int[a];
        // Step 1: store last 'a' elements
        for(int i = 0; i < a; i++){
            temp[i] = arr[n - a + i];
        }

        // Step 2: shift remaining elements to right
        for(int i = n - 1; i >= a; i--){
            arr[i] = arr[i - a];
        }

        // Step 3: copy temp to front
        for(int i = 0; i < a; i++){
            arr[i] = temp[i];
        }
    }

    
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };   // [6, 7, 1, 2, 3, 4, 5]
        int a = 2;
        rotate(arr, a);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
