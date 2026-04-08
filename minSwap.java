class minSwap {
    public static int minSwapp(int[] a, int[] b){
        int n=a.length;
        int swap=0;
        for(int i=0;i<n;i++){
            if(a[i]==b[i]){
                continue;
            }
            else{
                int j=i+1;
                while(j<n && a[j] !=b[i]){
                    j++;
                }
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                swap++;
            }
        }
        return swap;
    }
    public static void main(String[] args){
        int []a={3,8,6,4};
        int[]b={4,6,8,3};
        System.out.println(minSwapp(a, b));
    }
}