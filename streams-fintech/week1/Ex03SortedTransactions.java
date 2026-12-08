package week1;

import data.TransactionFactory;
import model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

/**
 * Demonstrates {@link java.util.Comparator} by sorting transactions by date and then by value. both in descending order.
 */
public class Ex03SortedTransactions {

    /**
     * Sorts the transactions by date and then by value, both in descending order, and prints them.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        List<Transaction> transactions = TransactionFactory.create();

        Function<Transaction, BigDecimal> transactionValue = Transaction::value;
        Function<Transaction, LocalDate> transactionDate = Transaction::date;

        Comparator<Transaction> byDateThenValueDescending = Comparator.comparing(transactionDate).thenComparing(transactionValue).reversed();

        List<Transaction> sortedTransactions = transactions.stream()
                .sorted(byDateThenValueDescending)
                .toList();

        /*
        First two lines:
        02 | 1234.31 | 2026-11-24
        01 | 154.00 | 2026-11-24
        Last two lines:
        04 | 999.99 | 2026-01-30
        14 | 242.67 | 2026-01-24
         */
        for (Transaction transaction : sortedTransactions) {
            System.out.println(transaction.id() + " | " + transaction.value() + " | " + transaction.date());
        }
    }
}
