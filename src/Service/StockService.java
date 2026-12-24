package Service;

import Entity.Stock;

import java.math.BigDecimal;
import java.util.Map;

public interface StockService {
    public Map<String, Stock> getAllStocks();
    public Map<String, BigDecimal> getAllStockPrices();
    public BigDecimal getStockPrice(String stockSymbol);
    public Stock getStock(String stockSymbol);
}
