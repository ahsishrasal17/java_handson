public class StringReverseWords {
    static void main() {
        String str = "My name is Ashish";
        String[] words = str.split(" ");
        StringBuffer str1 = new StringBuffer();

        for(int i=words.length-1;i>=0;i--){
            str1.append(words[i]).append(" ");
        }
        System.out.println(str1.toString().trim());
    }
}
