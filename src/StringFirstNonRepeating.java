import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class StringFirstNonRepeating {
    static void main() {
        String str = "swiss";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(char c : str.toCharArray()){
            map.put(c, map.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                System.out.println(entry.getKey());
                break;
            }
        }
    }
}
