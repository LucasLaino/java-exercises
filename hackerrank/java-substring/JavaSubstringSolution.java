import java.util.Scanner;

/**
 * HackerRank - Java Substring
 * https://www.hackerrank.com/challenges/java-substring/problem
 *
 * Prints the substring of String {@code s} in range from {@code start } to {@code end - 1}.
 */
public class JavaSubstringSolution {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            int start = sc.nextInt();
            int end = sc.nextInt();

            String substring = s.substring(start, end);
            System.out.println(substring); // lowo
        }
    }
}
