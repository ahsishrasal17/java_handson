public class ArrayMaxSubArray {
    static void main() {
        int[] arr = {1, -3, 4, -1, 2, 1, -5, 4};
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i< arr.length; i++){
            int current = 0;
            for(int j=i; j< arr.length; j++){
                current = current + arr[j];
                if(current > maxSum){
                    maxSum = current;
                }
            }
        }
        System.out.println(maxSum);
    }
}
