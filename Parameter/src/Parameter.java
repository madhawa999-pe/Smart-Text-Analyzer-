public class Parameter {
    static String TextAnalysing(String text, boolean countvowels, boolean countConsonants){

        int vowels = 0;
        int consonants = 0;

        text = text.toLowerCase();

        for(int i = 0; i< text.length(); i++ ) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
            String result = "";
            if(countvowels){
                result += "Vowels:" + vowels +"\n";
            }
            if (countConsonants){
                result += "Consonents :" + consonants + "\n";
            }
            if(!countvowels && !countConsonants){
                result = "No analysis selcted";
            }
            return result;

        }
    public static void main(String[]args){
        System.out.println(TextAnalysing("Hello World!", true, true));
        System.out.println(TextAnalysing("Java Programming", true, false));
        System.out.println(TextAnalysing("GitHub Repo", false, true));
    }
}
