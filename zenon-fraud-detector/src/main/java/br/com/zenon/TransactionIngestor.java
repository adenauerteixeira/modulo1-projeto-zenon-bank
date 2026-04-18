package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionIngestor {

    public static final int FRAUD_LIMIT = 100_000;

    public List<Transaction> read(String filename) {
        Path path = Path.of(filename);
        try {
            List<String> lines = Files.readAllLines (path);
            return lines.stream()
                    .skip(1)
                    .limit(FRAUD_LIMIT)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao ler o arquivo:" + filename, ex);
        }
    }

    private Optional<Transaction> parseTransaction(String line) {
        try {
            String[] chunks = line.split(",");

            int step = Integer.parseInt(chunks[0]);

            TransactionType type = TransactionType.valueOf(chunks[1]);

            if (chunks[2] == null || chunks[2].trim().isEmpty()) throw new IllegalArgumentException("0 valor de \"amount\" não pode ser nulo ou vazio");
            BigDecimal amount = BigDecimal.valueOf(Double.parseDouble (chunks [2]));

            if (chunks[4] == null || chunks[4].trim().isEmpty()) throw new IllegalArgumentException("0 valor de \"origin.oldBalance\" não pode ser nulo ou vazio");
            if (chunks[5] == null || chunks[5].trim().isEmpty()) throw new IllegalArgumentException("0 valor de \"origin.newBalance\" não pode ser nulo ou vazio");
            var origin = new TransactionCustomer(
                    chunks [3],
                    new BigDecimal(chunks [4]),
                    new BigDecimal(chunks [5]));

            if (chunks[7] == null || chunks[7].trim().isEmpty()) throw new IllegalArgumentException("0 valor de \"recipient.oldBalance\" não pode ser nulo ou vazio");
            if (chunks[8] == null || chunks[8].trim().isEmpty()) throw new IllegalArgumentException("0 valor de \"recipient.newBalance\" não pode ser nulo ou vazio");
            var recipient = new TransactionCustomer(
                    chunks [6],
                    new BigDecimal(chunks [7]),
                    new BigDecimal(chunks [8]));

            boolean isFraud = "1".equals(chunks[9]);

            boolean isFlaggedFraud = "1".equals(chunks [10]);

            return Optional.of(new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud));
        } catch (Exception ex) {
            System.err.println("Erro ao fazer o parse: " + line + " | " + ex);
//            ex.getStackTrace();
            return Optional.empty();
        }
    }

}
