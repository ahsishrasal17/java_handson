import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class StringRemoveDuplicates {
    static void main() {
        String str = "programming";

        Set<Character> set = new LinkedHashSet<>();
        for(char c : str.toCharArray()){
            set.add(c);
        }

        StringBuilder result = new StringBuilder();
        for(char c : set){
            result.append(c);
        }

        System.out.println(result);

    }
}
