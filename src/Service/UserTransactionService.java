package Service;

import Entity.Portfolio;
import Entity.Stock;
import Entity.Transaction;
import Entity.User;
import Enums.TransactionType;
import Repository.TransactionRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class UserTransactionService implements TransactionService {
    private TransactionRepository transactionRepository;
    private UserService userService;
    private StockService stockService;
    public UserTransactionService(TransactionRepository transactionRepository, UserService userService, StockServiceImpl stockServiceImpl) {
        this.transactionRepository = transactionRepository;
        this.userService = userService;
        this.stockService = stockServiceImpl;
    }
    @Override
    public List<Transaction> getTransactions() {
        return null;
    }

    @Override
    public List<Transaction> getTransactionsByUserId(int userId) {
        return transactionRepository.getTransactionsByuserId(userId);
    }

    @Override
    public void addTransaction(Transaction transaction) {
        transactionRepository.addTransaction(transaction);
    }

    @Override
    public boolean buyStock(String stockSymbol, BigDecimal buyingPrice, int quantity,User user){
        if(quantity<=0){
            throw new RuntimeException("Quantity should be greater than 0");
        }
        BigDecimal purchaseAmount = buyingPrice.multiply(BigDecimal.valueOf(quantity));
        Portfolio portfolio = user.getPortfolio();
        if(portfolio.getAvailableFund().compareTo(purchaseAmount)<=0){
            throw new RuntimeException("Insufficient fund");
        }
        portfolio.addHolding(stockSymbol,quantity);
        portfolio.decreaseAvailableFund(purchaseAmount);
        Stock stock = stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock, TransactionType.BUY,quantity,buyingPrice, user.getId(),purchaseAmount);
        addTransaction(transaction);
        return true;
    }

    @Override
    public boolean sellStock(String stockSymbol, BigDecimal sellingPrice, int quantity, User user){
        if(quantity<=0){
            throw new RuntimeException("Quantity should be greater than 0");
        }
        Portfolio portfolio = user.getPortfolio();
        Optional<Integer> stockQuanity = portfolio.getHoldingByStockSymbol(stockSymbol);
        int holdedquantity=0;
        if(stockQuanity.isPresent()){
            holdedquantity = stockQuanity.get();
        }
        if(holdedquantity<quantity){
            throw new RuntimeException("Provided Sell quantity is greater that available quantity");
        }
        BigDecimal sellingAmount = sellingPrice.multiply(BigDecimal.valueOf(quantity));
        portfolio.removeHolding(stockSymbol,quantity);
        portfolio.increaseAvailableFund(sellingAmount);
        Stock stock =  stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock,TransactionType.SELL,quantity,sellingPrice, user.getId(),sellingAmount);
        addTransaction(transaction);
        return true;
    }
    @Override
    public boolean increaseAvailabaleFunds(BigDecimal amount,User user){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new RuntimeException("Amount should be greater than 0");
        }
        user.getPortfolio().increaseAvailableFund(amount);
        return true;
    }
}
