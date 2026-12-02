package week1;

import data.TransactionFactory;
import model.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Demonstrates {@link java.util.function.UnaryOperator} applied to a list of
 * category names with {@code List.replaceAll}.
 */
public class Ex05NormalizeCategory {

    /**
     * Extracts the category names of the sample transactions into a mutable list,
     * normalizes them in place with {@code replaceAll} and prints the list before and after.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Supplier<List<Transaction>> transactionSupplier = TransactionFactory::create;

        Function<Transaction, String> transactionCategory = Transaction::category;

        UnaryOperator<String> normalizeCategory = s -> s.trim().toUpperCase();

        List<Transaction> transactions = transactionSupplier.get();
        List<String> categories = new ArrayList<>(
                transactions.stream().map(transactionCategory).toList()
        );

        System.out.println("Without replaceAll");
        /*
        First two lines:
        Pharmacy
        Groceries
        Last two lines:
        Travel
        Streaming
         */
        printCategories(categories);

        System.out.println("With replaceAll");
        categories.replaceAll(normalizeCategory);

        /*
        First two lines:
        PHARMACY
        GROCERIES
        Last two lines:
        TRAVEL
        STREAMING
         */
        printCategories(categories);
    }

    /**
     * Prints each category name of the given list, one per line.
     *
     * @param categories the category names to print
     */
    private static void printCategories(List<String> categories) {
        for (String category : categories) {
            System.out.println(category);
        }
    }
}
