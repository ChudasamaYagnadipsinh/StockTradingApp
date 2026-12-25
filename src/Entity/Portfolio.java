package Entity;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Portfolio {
    private BigDecimal availableFund;

    private final Map<String, Integer> holdings;

    public Portfolio(BigDecimal availableFund) {
        this.availableFund = availableFund;
        this.holdings = new HashMap<>();
    }

    public BigDecimal getAvailableFund() {
        return availableFund;
    }

    public void increaseAvailableFund(BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.availableFund = this.availableFund.add(amount);
    }

    public void decreaseAvailableFund(BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.availableFund = this.availableFund.subtract(amount);
    }

    public Map<String, Integer> getHoldings() {
        return Map.copyOf(holdings);
    }

    public Optional<Integer> getHoldingByStockSymbol(String stockSymbol) {
        return Optional.ofNullable(holdings.get(stockSymbol));
    }

    public void addHolding(String stockSymbol, int stockQuantity) {
        holdings.merge(stockSymbol, stockQuantity, Math::addExact);
    }

    public void removeHolding(String stockSymbol, int stockQuantity) {
        holdings.merge(stockSymbol, stockQuantity, Math::subtractExact);
        if(holdings.get(stockSymbol) == 0){
            holdings.remove(stockSymbol);
        }
    }

    public int getStockHoldings(String stockSymbol) {
        return holdings.get(stockSymbol);
    }
}
