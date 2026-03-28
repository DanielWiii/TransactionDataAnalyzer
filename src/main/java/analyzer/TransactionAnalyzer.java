package analyzer;

import model.Transaction;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TransactionAnalyzer {

    private List<Transaction> transactions;

    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public double calculateTotalAmount() {
        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public long countUniqueClients() {
        Set<String> idSet = new HashSet<>();

        for (Transaction transaction : transactions) {
            idSet.add(transaction.getSender());
        }
        return idSet.size();
    }

}
