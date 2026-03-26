import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StringReverseWordsArray {
    static void main() {
        String str = "My name is Ashish";
        List<String> list = Arrays.asList(str.split(" "));
        Collections.reverse(list);
        System.out.println(String.join(" ", list));
    }
}
