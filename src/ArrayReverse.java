public class ArrayReverse {
    static void main() {
        int[] arr = {10,50,60,70,90};
        int start = 0;
        int end = arr.length-1;

        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        for(int i : arr){
            System.out.println(arr[i]);
        }
    }
}
