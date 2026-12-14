public class Vowels {
    public static void main(String[] args) {
        String Sample = "Vedant";
        char[] vowel = { 'a', 'e', 'i', 'o', 'u' };
        int count = 0;
        for (int i = 0; i < (vowel.length); i++) {
            for (int j = 0; j < Sample.length(); j++) {
                if (Sample.charAt(j) == vowel[i]) {
                    count++;
                }
            }
        }
        System.out.println("Total number of vowels :- " + count);
    }
}
