public class LargestWord {
    public static String largest(String str){
        String[] word=str.split(" ");
        String largest="";
        for(int i=0;i<word.length;i++){
            if(word[i].length()>largest.length()){
                largest=word[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        String a="I am Ashish Singh ";
        System.out.println(largest(a));
    }
}
