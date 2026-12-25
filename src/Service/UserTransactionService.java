package Service;

import Entity.Stock;
import Entity.Transaction;
import Enums.TransactionType;
import Repository.TransactionRepository;
import exceptions.InsufficientFundsException;
import exceptions.InsufficientStockQuantityException;

import java.math.BigDecimal;
import java.util.List;

public class UserTransactionService implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final StockService stockService;
    private final PortfolioService portfolioService;
    public UserTransactionService(TransactionRepository transactionRepository, StockService stockService,PortfolioService portfolioService) {
        this.transactionRepository = transactionRepository;
        this.stockService = stockService;
        this.portfolioService = portfolioService;
    }
    @Override
    public List<Transaction> getTransactionsByUserId(int userId) {
        return transactionRepository.getTransactionsByUserId(userId);
    }

    private void addTransaction(Transaction transaction) {
        transactionRepository.addTransaction(transaction);
    }

    @Override
    public void buyStock(String stockSymbol,int quantity,int userId){
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity should be greater than 0");
        }
        BigDecimal buyingPrice = stockService.getStockPrice(stockSymbol);
        BigDecimal purchaseAmount = buyingPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal availableFunds = portfolioService.getAvailableFunds(userId);
        if(availableFunds.compareTo(purchaseAmount)<0){
            throw new InsufficientFundsException("Insufficient fund");
        }
        Stock stock = stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock, TransactionType.BUY,quantity,buyingPrice, userId,purchaseAmount);
        addTransaction(transaction);
        portfolioService.addHolding(userId,stockSymbol,quantity);
        portfolioService.decreaseAvailableFunds(userId,purchaseAmount);
    }

    @Override
    public void sellStock(String stockSymbol, int quantity, int userId){
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity should be greater than 0");
        }
        BigDecimal sellingPrice = stockService.getStockPrice(stockSymbol);
        int heldQuantity= portfolioService.getHeldQuantity(userId,stockSymbol);

        if(heldQuantity<quantity){
            throw new InsufficientStockQuantityException("Provided Sell quantity is greater that available quantity");
        }
        BigDecimal sellingAmount = sellingPrice.multiply(BigDecimal.valueOf(quantity));
        Stock stock =  stockService.getStock(stockSymbol);
        Transaction transaction = new Transaction(stock,TransactionType.SELL,quantity,sellingPrice, userId,sellingAmount);
        addTransaction(transaction);
        portfolioService.removeHolding(userId,stockSymbol,quantity);
        portfolioService.increaseAvailableFunds(userId,sellingAmount);
    }
}
