public class StringFirstNonRepeatingArray {
    static void main() {


    String str = "swiss";

    int[] count = new int[256];

    for(char c : str.toCharArray()){
        count[c]++;
    }

    for(char a : str.toCharArray()){
        if(count[a] == 1){
            System.out.println(a);
            break;
        }
    }
    }
}
