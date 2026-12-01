import java.util.Comparator;
import java.util.List;

/**
 * Demonstrates the main methods of {@link java.util.Comparator}:
 * {@code Compartor.comparing}, {@code compare}, {@code thenComparing} and {@code Comparator.naturalOrder},
 * plus its use with {@code Stream.map}.
 */
public class ComparatorExamples {

    /**
     * Runs each example and prints the result. The expected value
     * is written in a comment next to each call.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Comparator<Integer> integerComparator = Comparator.comparing(Integer::intValue);
        Comparator<String> sortPerSize = Comparator.comparing(s -> s.length());

        System.out.println(integerComparator.compare(0, 1)); // -1
        System.out.println(integerComparator.compare(1, 1)); // 0
        System.out.println(integerComparator.compare(2, 1)); // 1

        List<Integer> integerList = List.of(20, 50, 10, 40, 30).stream()
                .sorted(integerComparator)
                .toList();

        List<String> namesList = List.of("Maria Eduarda" ,"Lucas", "Bruno").stream()
                // Without Comparator.naturalOrder() "Lucas" would come before "Bruno"
                .sorted(sortPerSize.thenComparing(Comparator.naturalOrder()))
                .toList();

        List<String> namesListReversed = namesList.reversed().stream()
                .toList();

        System.out.println(integerList); // 10, 20, 30, 40, 50
        System.out.println(namesList); // Bruno, Lucas, Maria Eduarda
        System.out.println(namesListReversed); // Maria Eduarda, Lucas, Bruno
    }
}
