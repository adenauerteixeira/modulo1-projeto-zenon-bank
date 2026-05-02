package br.com.zenon;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactionByOriginName;

    public TransactionMapRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);

        this.transactionByOriginName =
                transactions
                        .stream()
                        .collect(
                                Collectors.toMap(transaction -> transaction.origin().name(),
                                        Function.identity()));
                                //Function.identity() é o mesmo que transaction -> transaction));
    }

    @Override
    public void save(Transaction transaction) {
        this.transactionByOriginName.putIfAbsent(transaction.origin().name(), transaction);
    }

    @Override
    public Optional<Transaction> findByOriginName(String originName) {
        return Optional.ofNullable (transactionByOriginName.get(originName));
    }
}
