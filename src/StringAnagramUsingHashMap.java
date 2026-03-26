import java.sql.SQLOutput;
import java.util.HashMap;

public class StringAnagramUsingHashMap {
    static void main() {
        String s1 = "Ashis h";
        String s2 = "hsihaA";

        s1 = s1.toLowerCase().replaceAll("\\s","");
        s2 = s2.toLowerCase().replaceAll("\\s","");

        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(char c : s2.toCharArray()){
            map.put(c, map.getOrDefault(c,0)-1);
        }

        boolean isAnagram = true;

        for(int val : map.values())
        {
            if(val != 0){
                isAnagram = false;
                break;
            }
        }
        System.out.println(isAnagram ? "Anagram" : "Not Angram");
    }

}
