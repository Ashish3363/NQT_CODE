// public class reverseArray {
//     public static int[] reverse(int[] a) {
//         int n = a.length;
//         int c = 0;
//         int[] b = new int[n];
//         for (int i = n - 1; i >= 0; i--) {
//             b[c] = a[i];
//             c++;
//         }
//         return b;
//     }

//     public static void main(String[] args) {
//         int[] a = { 1, 2, 3, 4, 5 };

//         int[] result = reverse(a);

//         for (int i = 0; i < result.length; i++) {
//             System.out.print(result[i] + " ");
//         }
//     }
// }


public class reverseArray {
    public static int[] reverse(int[] a) {
        int left=0;
        int right=a.length-1;
        while(left<right){
            int temp=a[left];
            a[left]=a[right];
            a[right]=temp;
            right--;
            left++;
        }
        return a;
        
    }

    public static void main(String[] args) {
         int[] a = { 1,4,8,0 };

        int[] result = reverse(a);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
