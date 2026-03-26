public class StringReverse2 {
    static void main() {
        String str = "ashish";
        StringBuilder str1 = new StringBuilder();

        for(int i=str.length()-1; i>=0; i--){
            str1.append(str.charAt(i));
        }
        System.out.println(str1);
    }
}
