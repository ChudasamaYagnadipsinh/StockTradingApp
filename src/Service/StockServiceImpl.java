package Service;

import Entity.Stock;
import Repository.StockRepository;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class StockServiceImpl implements StockService {
    private final StockRepository stockRepository;

    public StockServiceImpl(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    public Map<String,Stock> getAllStocks(){
        return stockRepository.getAllStocks();
    }
    @Override
    public Map<String, BigDecimal> getAllStockPrices(){
        return stockRepository.getStockPrices();
    }
    @Override
    public BigDecimal getStockPrice(String stockSymbol){
       return readLatestPrice(stockSymbol);
    }

    @Override
    public Stock getStock(String stockSymbol){
        return stockRepository.getStock(stockSymbol);
    }
    private BigDecimal readLatestPrice(String stockSymbol){
        return stockRepository.readLatestPrice(stockSymbol);
    }
}
