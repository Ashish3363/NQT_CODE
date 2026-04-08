public class countWord {
    public static int count(String str){
        String[] words=str.split("\\s+");
        // String[] words = str.trim().split("\\s+"); fix here
        int count=0;
        for(int i=0;i<words.length;i++){
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        String a="Hi i a  Ashish";
        System.out.println(count(a));
    }
}


// public static int count(String str) {
//     String[] words = str.trim().split("\\s+");
//     return words.length;
// }