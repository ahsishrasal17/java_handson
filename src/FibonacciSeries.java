public class FibonacciSeries {
    static void main() {
        int num=10, firstNum=0, secondNum=1;
        int nextNum = 0;

        for(int i=0; i<num; i++){
            System.out.print(firstNum + " , ");
            nextNum = firstNum + secondNum;
            firstNum = secondNum;
            secondNum = nextNum;
        }
    }
}
