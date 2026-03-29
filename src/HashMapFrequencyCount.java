import java.util.HashMap;
import java.util.Map;

public class HashMapFrequencyCount {
    static void main() {
        String str = "swiss";

        Map<Character, Integer> map = new HashMap<>();
        for(char c : str.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);
    }
}
