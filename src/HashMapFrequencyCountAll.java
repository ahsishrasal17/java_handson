import java.util.HashMap;
import java.util.Map;

public class HashMapFrequencyCountAll {
    static void main() {
        int[] arr = {1, 2, 2, 3, 1, 4};

        Map<Integer, Integer> map = new HashMap<>();

        for(int n : arr){
            map.put(n, map.getOrDefault(n,0) +1);
        }

        int maxFreqency = 0;
        for(int freq : map.values()){
            maxFreqency = Math.max(maxFreqency, freq);
        }

        int result = 0;
        for(int freq : map.values()){
            if(freq == maxFreqency){
                result += freq;
            }
        }

        System.out.println(result);
    }
}
