package Service;

import Entity.Stock;

import java.math.BigDecimal;
import java.util.Map;

public interface StockService {
    public Map<String, Stock> getAllstocks();
    public Map<String, BigDecimal> getAllstockPrices();
    public BigDecimal getStockPrice(String stockSymbol);
    public Stock getStock(String stockSymbol);
    public void GenerateStockValues(String fileName);
    public void clearAllFiles();
}
