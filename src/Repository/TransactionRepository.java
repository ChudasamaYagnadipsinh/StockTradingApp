package Repository;

import Entity.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionRepository {
    List<Transaction> transactions;
    public TransactionRepository() {
        transactions = new ArrayList<>();
    }
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    public List<Transaction> getTransactionsByuserId(int userId) {
       return transactions.stream().filter((t)->t.getUserId()==userId).toList();
    }

}
