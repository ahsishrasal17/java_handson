public class Factorial {
    static void main() {
        int num = 5;
        int sum = 1;

        for(int i=1; i<=num; i++){
            sum = sum * i;
        }
        System.out.println(sum);
    }
}
