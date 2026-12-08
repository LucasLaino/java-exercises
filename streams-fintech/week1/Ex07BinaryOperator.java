package week1;

import data.TransactionFactory;
import model.Transaction;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Demonstrates {@link java.util.function.BinaryOperator} by adding two BigDecimal values
 * and choosing the highest transaction using {@code BinaryOperator.maxBy} and {@code reduce}.
 */
public class Ex07BinaryOperator {

    /**
     * Prints the sum of the first two transactions, the highest transaction between them,
     * the total value of all transactions and the highest transaction value.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Supplier<List<Transaction>> transactionSupplier = TransactionFactory::create;

        Function<Transaction, BigDecimal> transactionValue = Transaction::value;

        BinaryOperator<BigDecimal> sum = BigDecimal::add;

        Comparator<Transaction> valueComparator = Comparator.comparing(transactionValue);

        BinaryOperator<Transaction> highestTransaction = BinaryOperator.maxBy(valueComparator);

        List<Transaction> transactions = transactionSupplier.get();

        Transaction firstTransaction = transactions.get(0);
        Transaction secondTransaction = transactions.get(1);

        BigDecimal firstValue = transactionValue.apply(firstTransaction);
        BigDecimal secondValue = transactionValue.apply(secondTransaction);

        BigDecimal sumOfTwo = sum.apply(firstValue, secondValue);
        System.out.println("Sum of two: " + sumOfTwo); // 1388.31

        Transaction highestOfTwo = highestTransaction.apply(firstTransaction, secondTransaction);
        // arguments in reverse order on purpose
        Transaction highestOfTwoReversed = highestTransaction.apply(secondTransaction, firstTransaction);

        // Transaction[id=02, account=NuBank account, category=Groceries, value=1234.31, date=2026-11-24, type=DEBIT]
        System.out.println("Highest of two: " + highestOfTwo);
        System.out.println("Highest of two reversed: " + highestOfTwoReversed);

        // Preview of week 2
        BigDecimal totalValue = transactions.stream().map(transactionValue).reduce(BigDecimal.ZERO, sum);
        System.out.println("Total value: " + totalValue); // 47134.93

        BinaryOperator<BigDecimal> highestValue = BinaryOperator.maxBy(Comparator.naturalOrder());

        // Preview of week 2
        transactions.stream().map(transactionValue).reduce(highestValue)
                .ifPresentOrElse(value -> System.out.println("Highest transaction value: " + value), () ->
                        System.out.println("No transactions found")); // 15000.00
    }
}
