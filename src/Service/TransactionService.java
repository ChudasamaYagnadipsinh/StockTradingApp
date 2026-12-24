package Service;

import Entity.Transaction;
import Entity.User;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {
    public List<Transaction> getTransactions();
    public List<Transaction> getTransactionsByUserId(int userId);
    public void addTransaction(Transaction transaction);
    public void buyStock(String stockSymbol, int quantity, User user);
    public void sellStock(String stockSymbol,  int quantity, User user);
    public void increaseAvailabaleFunds(BigDecimal amount,User user);
}
