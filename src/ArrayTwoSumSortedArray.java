public class ArrayTwoSumSortedArray {
    static void main() {
        int[] arr = {1, 2, 7, 8, 11, 15};
        int target = 9;
        int left = 0;
        int right = arr.length-1;

        while(left<right){
        int sum = arr[left] + arr[right];

        if(sum == target){
            System.out.println(arr[left] + " : " + arr[right] );
            left++;
            right--;
        } else if (sum > target) {
            right--;
        } else if (sum < target) {
            left++;
        }
        }
    }
}
