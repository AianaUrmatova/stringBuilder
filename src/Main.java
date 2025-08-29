import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(getReverseText("German tank"));
        String[] words = {"Салам", "дүйнө", "бул", "Java"};
        String result = joinText(words);
        System.out.println("Бириктирилген сап: " + result);

        String text = "фааначрпоршщчосвоус";
        int count = countVowels(text);
        System.out.println("unduu tamgalar " + count);
        System.out.println("soz jaz:");
        String word = scanner.nextLine();
        boolean result1 = isPalindrome(word);
        if (result1) {
            System.out.println(word + "  paliandrom");
        } else {
            System.out.println(word + "  paiandrom emes");
        }

        String sentense = "bul java tilindegi misal";
        String result2 = capitalizeWords(sentense);
        System.out.println(result);


        String text1 = "ABC";
        String asciiResult = convertToAscii(text1);
        System.out.println("ASCII менен: " + asciiResult);


    String sentence = "Бул  сүйлөмдө   көп   боштук  бар.";
    String result3 = removeSpaces(sentence);
        System.out.println("Натыйжа: "+result3);
}


        public static String getReverseText(String text) {
            StringBuilder text2 = new StringBuilder(text);
            return text2.reverse().toString();
        }

        public static String joinText(String[] words) {
            StringBuilder builder = new StringBuilder();
            for (String word : words) {
                builder.append(word).append(" ");
            }
            if (builder.length() > 0) {
                builder.setLength(builder.length() - 1);
            }
            return builder.toString();
        }

        public static int countVowels(String text) {

            String vowels = "аеёиоуыэюяAEЁИОУЫЭЮЯөүӨҮ";

            int count = 0;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);

                if (vowels.indexOf(ch) != -1) {
                    count++;

                }
            }
            return count;
        }

        public static boolean isPalindrome(String word) {
            StringBuilder reversed = new StringBuilder(word).reverse();
            return word.equalsIgnoreCase(reversed.toString());

        }

        public static String capitalizeWords(String sentence) {
            StringBuilder result = new StringBuilder();
            String[] words = sentence.split(" ");

            for (String word : words) {
                if (word.length() > 0) {
                    String capitalized = word.substring(0, 1).toUpperCase() + word.substring(1);
                    result.append(capitalized).append(" ");
                }
            }


            return result.toString().trim();
        }

        public static int countWords(String sentence) {

            String cleaned = sentence.trim();
            StringBuilder sb = new StringBuilder(cleaned);


            if (sb.length() == 0) {
                return 0;
            }


            String[] words = sb.toString().split("\\s+");

            return words.length;
        }

        public static String convertToAscii(String text) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                int ascii = (int) ch; // Тамганын ASCII коду

                sb.append(ascii);

                if (i != text.length() - 1) {
                    sb.append(" "); // Тамгалардын ортосуна боштук кошобуз
                }
            }

            return sb.toString();
        }public static String removeSpaces(String sentence) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            }
        }

        return sb.toString();
}}


