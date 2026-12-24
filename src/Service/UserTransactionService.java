package Service;

import Entity.Portfolio;
import Entity.Stock;
import Entity.Transaction;
import Entity.User;
import Enums.TransactionType;
import Repository.TransactionRepository;
import exceptions.InsufficientFundsException;
import java.math.BigDecimal;
import java.util.List;

public class UserTransactionService implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final StockService stockService;
    public UserTransactionService(TransactionRepository transactionRepository, StockService stockService) {
        this.transactionRepository = transactionRepository;
        this.stockService = stockService;
    }
    @Override
    public List<Transaction> getTransactionsByUserId(int userId) {
        return transactionRepository.getTransactionsByUserId(userId);
    }

    private void addTransaction(Transaction transaction) {
        transactionRepository.addTransaction(transaction);
    }

    @Override
    public void buyStock(String stockSymbol,int quantity,User user){
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity should be greater than 0");
        }
        BigDecimal buyingPrice = stockService.getStockPrice(stockSymbol);
        BigDecimal purchaseAmount = buyingPrice.multiply(BigDecimal.valueOf(quantity));
        Portfolio portfolio = user.getPortfolio();
        if(portfolio.getAvailableFund().compareTo(purchaseAmount)<0){
            throw new InsufficientFundsException("Insufficient fund");
        }
        Stock stock = stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock, TransactionType.BUY,quantity,buyingPrice, user.getId(),purchaseAmount);
        addTransaction(transaction);
        portfolio.addHolding(stockSymbol,quantity);
        portfolio.decreaseAvailableFund(purchaseAmount);
    }

    @Override
    public void sellStock(String stockSymbol, int quantity, User user){
        if(quantity<=0){
            throw new RuntimeException("Quantity should be greater than 0");
        }
        BigDecimal sellingPrice = stockService.getStockPrice(stockSymbol);
        Portfolio portfolio = user.getPortfolio();
        int heldQuantity= portfolio.getHoldingByStockSymbol(stockSymbol).orElse(0);

        if(heldQuantity<quantity){
            throw new IllegalArgumentException("Provided Sell quantity is greater that available quantity");
        }
        BigDecimal sellingAmount = sellingPrice.multiply(BigDecimal.valueOf(quantity));
        Stock stock =  stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock,TransactionType.SELL,quantity,sellingPrice, user.getId(),sellingAmount);
        addTransaction(transaction);
        portfolio.removeHolding(stockSymbol,quantity);
        portfolio.increaseAvailableFund(sellingAmount);
    }
    @Override
    public void increaseAvailabaleFunds(BigDecimal amount,User user){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount should be greater than 0");
        }
        user.getPortfolio().increaseAvailableFund(amount);
    }
}
