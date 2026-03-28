import analyzer.TransactionAnalyzer;
import model.Transaction;
import reader.CsvDataReader;
import reader.DataReader;

import java.util.List;

public class Main {
    public static void main (String[] args) {
        System.out.println("=== Transaction Data Analyzer ===");
        System.out.println("Lese Daten ein...\n");

        DataReader reader = new CsvDataReader();

        String filePath = "src/main/resources/test-data.csv";
        List<Transaction> transactions = reader.readData(filePath);

        if (transactions != null && !transactions.isEmpty()) {
            TransactionAnalyzer transactionAnalyzer = new TransactionAnalyzer(transactions);

            double totalTransactionsAmount = transactionAnalyzer.calculateTotalAmount();
            long totalClients = transactionAnalyzer.countUniqueClients();

            System.out.println("Gesamtumsatz: " + totalTransactionsAmount + " EUR");
            System.out.println("Einzigartige Kunden: " + totalClients);
        } else {
            System.out.println("Keine Daten zum Analysieren gefunden.");
        }
    }

}
