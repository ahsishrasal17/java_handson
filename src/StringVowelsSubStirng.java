import java.util.HashSet;
import java.util.Set;

public class StringVowelsSubStirng {

    public static void main() {
        String word = "aeiouu";
        System.out.println(countVowelSubstrings(word));
    }

    public static int countVowelSubstrings(String word){
        int count = 0;
        for(int i=0; i<word.length(); i++) {
            Set<Character> set = new HashSet<>();

            for (int j = i; j < word.length(); j++) {
                char c = word.charAt(j);

                if ("aeiou".indexOf(c) == -1) {
                    break;
                }

                set.add(c);

                if(set.size() == 5){
                    count++;
            }
            }
        }
        return count;
    }
}
