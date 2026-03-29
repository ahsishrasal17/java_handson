public class ArrayTwoSum {
    static void main() {
        int[] arr = {5,2,7,9,3};
        int target = 9;

        for(int i=0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++)
            {
                if(arr[i] + arr[j] == target){
                    System.out.println("Indexes are - " + i + " : " + j);
                    System.out.println("Elements are - " + arr[i] + " : " + arr[j]);
                }
            }
        }
    }
}
