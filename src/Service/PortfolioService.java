package Service;

import Entity.Portfolio;

import java.math.BigDecimal;

public interface PortfolioService {
    public void increaseAvailableFunds(int userId, BigDecimal amount);
    public void decreaseAvailableFunds(int userId, BigDecimal amount);
    public void addHolding(int userId,String stockSymbol,int quantity);
    public void removeHolding(int userId,String stockSymbol,int quantity);
    public int getHeldQuantity(int userId,String stockSymbol);
    public BigDecimal getAvailableFunds(int userId);
    public Portfolio getUserPortfolio(int userId);
}
