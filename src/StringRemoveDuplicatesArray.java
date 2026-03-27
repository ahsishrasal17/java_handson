public class StringRemoveDuplicatesArray {
    static void main() {
        String str = "programming";

        boolean[] seen = new boolean[256];
        StringBuilder result = new StringBuilder();

        for(char c : str.toCharArray()){
            if(!seen[c]){
                seen[c] = true;
                result.append(c);
            }
        }
        System.out.println(result.toString());
    }
}
