import java.util.Scanner;
public class WheelOfFortune {
    static String getWord(int n) {
        if (n == 0) return "JAVA";
        if (n == 1) return "ARRAY";
        if (n == 2) return "SCANNER";
        if (n == 3) return "PROGRAM";
        return "KEYBOARD";
    }
    static String makeMask(String word, String guessed) {
        String mask = "";
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (guessed.indexOf(c) >= 0) {
                mask = mask + c + " ";
            } else {
                mask = mask + "_ ";
            }
        }
        return mask;
    }
    static boolean isWon(String word, String guessed) {
        return makeMask(word, guessed).indexOf("_") < 0;
    }
    static int countLetter(String word, char letter) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = getWord((int) (Math.random() * 5));
        String guessed = "";   // все названные буквы, например "AJZ"
        int attempts = 6;
        int score = 0;
        System.out.println("=== WHEEL OF FORTUNE ===");
        while (attempts > 0 && !isWon(word, guessed)) {
            System.out.println();
            System.out.println("Word: " + makeMask(word, guessed));
            System.out.println("Score: " + score + "   Attempts left: " + attempts);
            System.out.print("Guess: ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Invalid input. Enter one letter A-Z.");
                continue;
            }
            char letter = input.charAt(0);
            if (guessed.indexOf(letter) >= 0) {
                System.out.println("You already guessed " + letter + ".");
                continue;
            }
            guessed = guessed + letter;
            int count = countLetter(word, letter);
            if (count > 0) {
                score = score + count * 10;
                System.out.println("Correct! +" + (count * 10) + " points.");
            } else {
                attempts--;
                System.out.println("Wrong letter!");
            }
        }
        System.out.println();
        if (isWon(word, guessed)) {
            System.out.println("YOU WIN!");
        } else {
            System.out.println("YOU LOSE!");
        }
        System.out.println("Word: " + word);
        System.out.println("Score: " + score);
    }
}