package Service;

import Entity.Transaction;

import java.util.List;

public interface TransactionService {
    public List<Transaction> getTransactionsByUserId(int userId);
    public void buyStock(String stockSymbol, int quantity, int userId);
    public void sellStock(String stockSymbol,  int quantity, int userId);
}
