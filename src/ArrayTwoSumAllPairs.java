import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayTwoSumAllPairs {
    static void main() {
        int[] arr = {1,2,8,7,9,5,6,0};
        int target = 9;
        List<List<Integer>> list = twoSumPairs(arr,target);
        for(List<Integer> pair : list){
            System.out.println(pair);
        }
    }

    static List<List<Integer>> twoSumPairs(int[] arr, int target){
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] + arr[j] == target) {
                    result.add(Arrays.asList(arr[i], arr[j]));
                }
            }
        }
        System.out.println(result);
        return result;
    }
}
