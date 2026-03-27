public class ArrayReverse2 {
    static void main() {


        int[] arr = {10, 20, 30, 40, 50};
        int[] reversed = new int[arr.length];

        for (int i = 0; i < arr.length; i++){
            reversed[i] = arr[arr.length-1];
        }

        for (int i : reversed){
            System.out.println(arr[i]);
        }
    }
}
