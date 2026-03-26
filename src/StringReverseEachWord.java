public class StringReverseEachWord {
    static void main() {
        String str = "My name is Ashish";
        String[] arr = str.split(" ");
        StringBuilder result = new StringBuilder();

        for(String word : arr){
            result.append(new StringBuilder(word).reverse()).append(" ");
        }
        System.out.println(result);
    }
}
