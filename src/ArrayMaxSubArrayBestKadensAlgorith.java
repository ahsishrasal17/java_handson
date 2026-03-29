public class ArrayMaxSubArrayBestKadensAlgorith {
    static void main() {
        int[] arr = {1,-3,4,-1,2,1,-5,4};
        int currentSum = arr[0];
        int maxSum = arr[0];

        for(int i=1; i< arr.length;i++){
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(currentSum, maxSum);
        }
        System.out.println(maxSum);
    }
}
