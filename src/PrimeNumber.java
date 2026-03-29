public class PrimeNumber {
    static void main() {
        int num = 7;
        int count = 0;

        for(int i=1; i<=num;i++){
            if(num % i == 0){
                count++;
            }
        }
        System.out.println(count == 2 ? "Prime" : "Not Prime");
    }
}
