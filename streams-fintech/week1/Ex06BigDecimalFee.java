package week1;

import data.TransactionFactory;
import model.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Demonstrates {@link java.util.function.BiFunction} by adding a fixed percentage to each
 * transaction value.
 */
public class Ex06BigDecimalFee {

    private static final BigDecimal PERCENT_FEE = BigDecimal.valueOf(2);
    private static final BigDecimal PERCENT_BASE = BigDecimal.valueOf(100);

    /**
     * Adds a fix percentage equal to 2% in each transaction value and converts the results to a String.
     *
     * <p>Prints each value before and after adding the percentage on same line separated by {@code ->}.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Supplier<List<Transaction>> transactionSupplier = TransactionFactory::create;

        BiFunction<BigDecimal, BigDecimal, BigDecimal> addFee = (value, percent) ->
            value.multiply(percent).divide(PERCENT_BASE, 2, RoundingMode.HALF_EVEN).add(value);

        Function<BigDecimal, String> addFeeAsText = BigDecimal::toString;

        BiFunction<BigDecimal, BigDecimal, String> sumValueToString = addFee.andThen(addFeeAsText);

        List<Transaction> transactions = transactionSupplier.get();

        /*
        First two lines:
        154.00 -> 157.08
        1234.31 -> 1259.00
        Last two lines:
        1987.43 -> 2027.18
        69.99 -> 71.39
         */
        transactions.forEach(t -> System.out.println(
                t.value() + " -> " + sumValueToString.apply(t.value(), PERCENT_FEE))
        );
    }
}
