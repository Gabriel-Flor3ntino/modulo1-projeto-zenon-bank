package br.com.zenon;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class DBMain {

    void main() {

        ConnectionFactory.getConnection();
        IO.println("Conexão com o DB criada! :)");

        var repository = new TransactionSQLRepository();

        var transactionIngestor = new TransactionIngestor();

        long starTimeSQL = System.nanoTime();
        List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
        IO.println(transactions.size());

        IO.println("Iniciando adicao das transacoes no BD...");
        transactions.forEach(repository::save);
        
        long endTimeSQL = System.nanoTime();
        IO.println("Tempo de inserção - SQL (ms): " + (endTimeSQL - starTimeSQL) / 1_000_000);

        repository.findByOriginName("C1231006815")
                .ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: C1231006815"));

    }

}
