public class ReverseNumberNegative {
    static void main() {
        int num = -123;
        boolean isNegative = num < 0;
        num = Math.abs(num);

        int result = 0;

        while(num>0){
            int lastNum = num % 10;
            result = result * 10 + lastNum;
            num = num / 10;
        }

        if(isNegative){
            result = -result;
        }
        System.out.println(result);
    }
}
