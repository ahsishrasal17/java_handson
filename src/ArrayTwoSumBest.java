import java.util.HashMap;
import java.util.Map;

public class ArrayTwoSumBest {
    static void main() {
        int[] arr ={3,2,7,9,1};
        int target = 9;

        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int result = target - arr[i];

            if(map.containsKey(result)){
                System.out.println("Indexes are - " + map.get(result) + " : " + i);
                System.out.println("Values are - " + result + " : " + arr[i]);
                return;
            }
            map.put(arr[i], i);
        }
    }
}
