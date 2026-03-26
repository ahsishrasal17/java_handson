public class StringAnagramBest {
    static void main() {
        String s1 = "Ashis  h";
        String s2 = "his sha";

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        s1 = s1.replaceAll("\\s","");
        s2 = s2.replaceAll("\\s", "");



        int[] count = new int[300];

        for(int i=0; i<s1.length(); i++){
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }

        boolean isAnagram = true;

        for(int c : count){
            if (c!=0){
                isAnagram = false;
                break;
            }
        }

        if(isAnagram){
            System.out.println("Anagram");
        }else {
            System.out.println("Not Anagam");
        }
    }
}
