import java.util.Scanner;

public class BreakWordsJava {
    
    // Inserts a space in the middle of words with even length >= 4
    public static String breakWords(String input) {
        StringBuilder result = new StringBuilder();
        String[] words = input.split(" ");
        
        for (int k = 0; k < words.length; k++) {
            String word = words[k];
            if (word.length() >= 4 && word.length() % 2 == 0) {
                // Insert space in the middle of the word
                int mid = word.length() / 2;
                word = word.substring(0, mid) + " " + word.substring(mid);
            }
            result.append(word);
            if (k != words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputLine = sc.nextLine();
        sc.close();
        
        String output = breakWords(inputLine);
        System.out.println(output);
    }
}
