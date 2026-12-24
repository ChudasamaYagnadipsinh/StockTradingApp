package Service;

import Entity.Portfolio;
import Repository.UserRepository;

import javax.sound.sampled.Port;
import java.math.BigDecimal;

public class PortfolioServiceImpl implements PortfolioService {
    private final UserRepository userRepository;

    public PortfolioServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public Portfolio getUserPortfolio(int userId) {
        return userRepository.getUserPortfolio(userId);
    }
    @Override
    public void increaseAvailableFunds(int userId, BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw  new IllegalArgumentException("Amount should be Greater Than Zero");
        }
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        portfolio.increaseAvailableFund(amount);
    }
    @Override
    public void decreaseAvailableFunds(int userId, BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw  new IllegalArgumentException("Amount should be Greater Than Zero");
        }
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        portfolio.decreaseAvailableFund(amount);
    }
    @Override
    public void addHolding(int userId,String stockSymbol,int quantity) {
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        portfolio.addHolding(stockSymbol,quantity);
    }
    @Override
    public void removeHolding(int userId,String stockSymbol,int quantity) {
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        portfolio.removeHolding(stockSymbol,quantity);
    }
    @Override
    public int getHeldQuantity(int userId,String stockSymbol) {
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        return portfolio.getHoldingByStockSymbol(stockSymbol).orElse(0);
    }
    @Override
    public BigDecimal getAvailableFunds(int userId){
        Portfolio portfolio = userRepository.getUserPortfolio(userId);
        return portfolio.getAvailableFund();
    }

}
