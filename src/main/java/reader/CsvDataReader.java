package reader;

import model.Transaction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CsvDataReader implements DataReader {

    @Override
    public List<Transaction> readData(String filePath) {
        List<Transaction> transactionsList = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            for (String line : lines) {
                if (line.isBlank()) continue;
                String[] data = line.split(",");

                String id = data[0];
                LocalDate date = LocalDate.parse(data[1]);
                double amount = Double.parseDouble(data[2]);
                String sender = data[3];
                String receiver = data[4];

                Transaction dataTransaction = new Transaction(id, date, amount, sender, receiver);
                transactionsList.add(dataTransaction);
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        return transactionsList;
    }
}
