import java.util.HashSet;
import java.util.Set;

public class StringLongestNonDuplicateSubStringSliding {
    static void main() {
        String str = "abcacbadd";
        System.out.println(longestSubString(str));
    }

    public static int longestSubString(String str){

        Set<Character> set = new HashSet<>();

        int left=0, maxCount =0;

        for(int right = 0; right < str.length(); right++){
            char c = str.charAt(right);

            while(set.contains(c)){
                set.remove(str.charAt(left));
                left++;
            }

            set.add(c);
            maxCount = Math.max(maxCount, right-left+1);
        }

        return maxCount;
    }
}
