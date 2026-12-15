# Streams Fintech

Functional programming exercises on a small fintech domain.

## Domain model

- `Transaction` (record) - a financial transaction.
- `TransactionType` (enum) - `CREDIT` or `DEBIT`.
- `TransactionFactory` - sample data, with boundary values around 1000 and 5000.

## Exercises

| #  | File                                                        | Concept               | Status  |
|----|-------------------------------------------------------------|-----------------------|---------|
| 01 | [Ex01FilterByAmount](week1/Ex01FilterByAmount.java)         | Predicate             | Done    |
| 02 | [Ex02StatementLine](week1/Ex02StatementLine.java)           | Function              | Done    |
| 03 | [Ex03SortedTransactions](week1/Ex03SortedTransactions.java) | Comparator            | Done    |
| 04 | [Ex04SupplierConsumer](week1/Ex04SupplierConsumer.java)     | Supplier and Consumer | Done    |
| 05 | [Ex05NormalizeCategory](week1/Ex05NormalizeCategory.java)   | UnaryOperator         | Done    |
| 06 | [Ex06BigDecimalFee](week1/Ex06BigDecimalFee.java)           | BiFunction            | Done    |
| 07 | [Ex07BinaryOperator](week1/Ex07BinaryOperator.java)         | BinaryOperator        | Done    |
| 09 | [Ex09TotalValueByType](week2/Ex09TotalValueByType.java)     | reduce                | Done    |

`Ex08 consists in refactoring Ex01 to 07 with method reference where is possible.`
