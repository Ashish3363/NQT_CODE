public class BubbleSort {
    public static void bSort(int [] a){
        int n=a.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[]arr={64, 34, 25, 12, 22, 11, 90};
        bSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}


// Because after n-1 passes, all elements are sorted.
// Why n - i - 1?
// After every pass, the largest element goes to the end, so no need to check it again.