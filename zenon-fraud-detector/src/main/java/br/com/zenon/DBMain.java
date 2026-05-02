package br.com.zenon;

//import java.sql.Connection;

import java.math.BigDecimal;
import java.util.List;

public class DBMain {

    void main()  {

        TransactionSQLRepository repository = new TransactionSQLRepository();

        var transactionIngestor = new TransactionIngestor();

        long startTimeSQL = System.nanoTime();
        List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
        IO.println("Total de transações: " + transactions.size());

        IO.println("Iniciando gravação no BD...");
        transactions.forEach(repository::save);

        long endTimeSQL = System.nanoTime();
        IO.println("Tempo de inserção - List (ms): " + (endTimeSQL - startTimeSQL) / 1_000_000.0);

        repository.findByOriginName("C1231006815").ifPresentOrElse (IO::println, () -> IO.println("Transacao nao encontrada para " + "C1000001"));
    }
}
