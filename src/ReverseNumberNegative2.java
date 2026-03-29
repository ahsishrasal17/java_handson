public class ReverseNumberNegative2 {
    static void main() {
        int num = -123;
        int result = 0;

        while(num != 0){
            int lastNum = num % 10;
            result = result * 10 + lastNum;
            num = num/10;
        }
        System.out.println(result);
    }
}
