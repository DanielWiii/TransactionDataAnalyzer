package analyzer;

import model.Transaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactionAnalyzerTest {

    @Test
    public void testCalculateTotalAmount() {
        Transaction t1 = new Transaction("TX1", LocalDate.now(), 100.0, "DE1", "DE2");
        Transaction t2 = new Transaction("TX2", LocalDate.now(), -20.0, "DE1", "DE3");
        Transaction t3 = new Transaction("TX3", LocalDate.now(), 50.0, "DE4", "DE1");

        List<Transaction> testTransactions = List.of(t1, t2, t3);

        TransactionAnalyzer testAnalyzer = new TransactionAnalyzer(testTransactions);

        double result = testAnalyzer.calculateTotalAmount();

        assertEquals(130.0, result, "Die berechnete Summe sollte exakt 130.0 sein!");
    }

    @Test
    public void testCountUniqueClients() {
        Transaction t1 = new Transaction("TX1", LocalDate.now(), 100.0, "DE1", "DE2");
        Transaction t2 = new Transaction("TX2", LocalDate.now(), -20.0, "DE1", "DE3");
        Transaction t3 = new Transaction("TX3", LocalDate.now(), 50.0, "DE4", "DE1");

        List<Transaction> testTransactions = List.of(t1, t2, t3);

        TransactionAnalyzer testAnalyzer = new TransactionAnalyzer(testTransactions);

        long result = testAnalyzer.countUniqueClients();

        assertEquals(2, result, "Die Anzahl der einzigartigen Kunden sollte 2 sein!");
    }
}
