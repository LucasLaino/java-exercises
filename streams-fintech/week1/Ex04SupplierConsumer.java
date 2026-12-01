package week1;

import data.TransactionFactory;
import model.Transaction;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Demonstrates the {@link java.util.function.Supplier} and {@link java.util.function.Consumer}
 * by creating transactions sample list with Supplier and printing them with Consumer.
 */
public class Ex04SupplierConsumer {

    /**
     * Creates the transactions sample list with Supplier and prints them with Consumer.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Supplier<List<Transaction>> transactionsSupplier = TransactionFactory::create;

        // Prints the transactions in the format id | date | value
        Consumer<Transaction> printTransaction = transaction -> System.out.println(transaction.id() + " | " +
                transaction.date() + " | " + transaction.value());

        /*
        First two lines:
        01 | 2026-11-24 | 154.00
        02 | 2026-11-24 | 1234.31
        Last two lines:
        24 | 2026-06-27 | 1987.43
        25 | 2026-08-17 | 69.99
         */
        List<Transaction> transactionsList = transactionsSupplier.get();
        transactionsList.forEach(printTransaction);
    }
}
