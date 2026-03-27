public class ArrayMinMax {
    static void main() {
        int[] arr = {10, 90, 50, 60, 30, 5};
        int[] arr1 = minmax(arr);
        System.out.println("Min = " + arr1[0]);
        System.out.println("Max = " + arr[1]);
    }

    static int[] minmax(int[] arr) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return new int[]{min,max};
    }
}

