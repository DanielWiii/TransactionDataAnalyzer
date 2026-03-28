package reader;

import model.Transaction;

import java.util.List;

public interface DataReader {

    List<Transaction> readData(String filePath);

}
