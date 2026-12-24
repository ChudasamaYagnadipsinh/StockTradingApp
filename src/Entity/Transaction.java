package Entity;

import Enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final Stock stock;
    private final TransactionType transactionType;
    private final int stockQuantity;
    private final BigDecimal stockPrice;
    private final BigDecimal transactionAmount;
    private final LocalDateTime transactionDate;
    private final int userId;

    public Transaction(Stock stock, TransactionType transactionType, int stockQuantity,BigDecimal stockCurruntPrice,int userId,BigDecimal transactionAmount) {
        this.stock = stock;
        this.transactionType = transactionType;
        this.stockQuantity = stockQuantity;
        this.transactionAmount = transactionAmount;
        this.transactionDate = LocalDateTime.now();
        this.stockPrice = stockCurruntPrice;
        this.userId = userId;
    }
    public Stock getStock() {
        return stock;
    }
    public TransactionType getTransactionType() {
        return transactionType;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }
    public int getUserId() {
        return userId;
    }
    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

}
