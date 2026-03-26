import java.sql.SQLOutput;

public class StringVowelsAndConsonants {
    static void main() {
        String str = "Ashish";
        str = str.toLowerCase();

        int vowelsCount = 0, consonantsCount = 0;

        StringBuilder vowels = new StringBuilder();
        StringBuilder consonants = new StringBuilder();

        for(char c : str.toCharArray()){
            if(c >= 'a' && c <= 'z'){
                if("aeiou".indexOf(c) != -1){
                    vowelsCount++;
                    vowels.append(c);
                }else{
                    consonantsCount++;
                    consonants.append(c);
                }
            }
        }
        System.out.println("Vowels Count = " + vowelsCount);
        System.out.println("Vowels are = " + vowels);
        System.out.println("Consonants Count = " + consonantsCount);
        System.out.println("Consonants are =" + consonants);
    }
}
