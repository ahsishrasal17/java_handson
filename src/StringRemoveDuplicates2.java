import java.util.HashSet;
import java.util.Set;

public class StringRemoveDuplicates2 {
    static void main() {
        String str = "programming";

        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();

        for(char c : str.toCharArray()){
            if(!seen.contains(c)){
                seen.add(c);
                result.append(c);
            }
        }
        System.out.println(result.toString());
    }
}
