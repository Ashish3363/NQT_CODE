public class frequencyCount {
    public static void main(String[] args){
        int[] arr={10 ,5, 10, 15, 10, 5};
        boolean[] visited=new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]) continue;
            int count=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]==arr[i]){
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(arr[i]+" "+count);
        }
    }
}
