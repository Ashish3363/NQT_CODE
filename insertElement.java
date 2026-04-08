// Input: N = 5, array[] = {1,2,3,4,5}
// insertbeginning(6)
// insertending(7)
// insertatpos(8,4)

// Output: 6,1,2,8,3,4,5,7

public class insertElement {
    public static void main(String [] args){
        int[] arr={1, 2, 3, 4, 5};
        int n=arr.length;
        int[] arr1=new int[n+3];
        arr1[0]=6;
        for(int i=0;i<n;i++){
            arr1[i+1]=arr[i];
        }
        n=n+1;
        int pos=3;
        for(int i=n;i>pos;i--){
            arr1[i]=arr1[i-1];
        }
        arr1[pos]=8;
        n++;
        arr1[n]=7;
        n++;

        for(int i=0;i<n;i++){
            System.out.println(arr1[i]+" ");
        }
    }
}



// public class InsertElements {

//     // Insert at beginning
//     public static int insertBeginning(int[] arr, int n, int value) {
//         for (int i = n; i > 0; i--) {
//             arr[i] = arr[i - 1];
//         }
//         arr[0] = value;
//         return n + 1;
//     }

//     // Insert at position
//     public static int insertAtPosition(int[] arr, int n, int value, int pos) {
//         for (int i = n; i > pos; i--) {
//             arr[i] = arr[i - 1];
//         }
//         arr[pos] = value;
//         return n + 1;
//     }

//     // Insert at end
//     public static int insertEnd(int[] arr, int n, int value) {
//         arr[n] = value;
//         return n + 1;
//     }

//     public static void main(String[] args) {

//         int[] arr = new int[10]; // extra space
//         int n = 5;

//         // initial values
//         arr[0] = 1;
//         arr[1] = 2;
//         arr[2] = 3;
//         arr[3] = 4;
//         arr[4] = 5;

//         // Step 1: insert at beginning
//         n = insertBeginning(arr, n, 6);

//         // Step 2: insert at position (pos = 3 → index 3)
//         n = insertAtPosition(arr, n, 8, 3);

//         // Step 3: insert at end
//         n = insertEnd(arr, n, 7);

//         // Print result
//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }
// }