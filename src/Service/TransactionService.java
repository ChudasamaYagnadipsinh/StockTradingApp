package Service;

import Entity.Transaction;
import Entity.User;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {
    public List<Transaction> getTransactions();
    public List<Transaction> getTransactionsByUserId(int userId);
    public void addTransaction(Transaction transaction);
    public boolean buyStock(String stockSymbol, BigDecimal buyingPrice, int quantity, User user);
    public boolean sellStock(String stockSymbol, BigDecimal sellingPrice, int quantity, User user);
    public boolean increaseAvailabaleFunds(BigDecimal amount,User user);
}
