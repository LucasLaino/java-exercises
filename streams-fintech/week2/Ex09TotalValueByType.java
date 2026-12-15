package week2;

import data.TransactionFactory;
import model.Transaction;
import model.TransactionType;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Demonstrates {@code reduce} by calculating the total of credit and debit transactions.
 */
public class Ex09TotalValueByType {

    private static final Supplier<List<Transaction>> TRANSACTION_SUPPLIER = TransactionFactory::create;

    private static final List<Transaction> TRANSACTIONS = TRANSACTION_SUPPLIER.get();

    private static final Predicate<Transaction> IS_DEBIT = t -> t.type() == TransactionType.DEBIT;
    private static final Predicate<Transaction> IS_CREDIT = t -> t.type() == TransactionType.CREDIT;

    private static final Function<Transaction, BigDecimal> VALUE_WITH_SIGNAL = t -> {
        if (IS_DEBIT.test(t)) { return t.value().negate(); }
        return t.value();
    };

    private static final BinaryOperator<BigDecimal> SUM = BigDecimal::add;

    /**
     * Prints the total of debit transactions, as a negative value, and the total of credit transactions on separate lines.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        BigDecimal totalOfDebitTransactions = totalValueByType(IS_DEBIT);
        System.out.println("Total of debit transactions: " + totalOfDebitTransactions); // -7002.80

        BigDecimal totalOfCreditTransactions = totalValueByType(IS_CREDIT);
        System.out.println("Total of credit transactions: " + totalOfCreditTransactions); // 40132.13
    }

    /**
     * Sums the values of the transactions selected by the given predicate, counting debits as negative values.
     *
     * @param ruleOfType Predicate that filter witch transactions are included in the sum
     * @return the sum of transactions by type, or zero if no transactions are filtered
     */
    private static BigDecimal totalValueByType(Predicate<Transaction> ruleOfType) {
        return TRANSACTIONS.stream().filter(ruleOfType).map(VALUE_WITH_SIGNAL).reduce(BigDecimal.ZERO, SUM);
    }
}
