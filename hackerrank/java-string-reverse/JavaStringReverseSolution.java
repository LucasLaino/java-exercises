import java.util.Scanner;

/**
 * HackerRank - Java String Reverse
 * https://www.hackerrank.com/challenges/java-string-reverse/problem
 *
 * Reads one String input and prints {@code Yes} if it is a palindrome, otherwise prints {@code No}.
 */
public class JavaStringReverseSolution {

    public static void main(String[] args) {

        try (Scanner scan = new Scanner(System.in)) {
            String word = scan.nextLine();
            StringBuilder wordReversed = new StringBuilder(word).reverse();

            String answer = word.contentEquals(wordReversed) ? "Yes" : "No";
            System.out.println(answer);
        }
    }
}
