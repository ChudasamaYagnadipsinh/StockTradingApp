package Repository;

import Entity.Stock;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class StockRepository {
    private final Map<String, Stock> stocks;
    private final Map<String, BigDecimal> stockPrices;
    private static final Path DATA_DIRECTORY =
            Path.of("src", "Data");
    public StockRepository() {
        stocks = new HashMap<>();
        stockPrices = new HashMap<>();
        initializeStocks();
    }
    private void initializeStocks() {

        stocks.put("TCS", new Stock(
                1, "TCS", "Tata Consultancy Services", "IT"));

        stocks.put("RELIANCE", new Stock(
                2, "RELIANCE", "Reliance Industries Limited",
                "Refineries & Marketing"));

        stocks.put("INFY", new Stock(
                3, "INFY", "Infosys Limited", "IT"));
    }
    public  Stock getStock(String stockSymbol) {
        return stocks.get(stockSymbol);
    }
    public Map<String, Stock> getAllStocks() {
        return Map.copyOf(stocks);
    }
    public void clearAllFiles(){
        for(String stockSymbol : stocks.keySet()){
            String fileName = stockSymbol + ".txt";
            clearFile(fileName);
        }
    }
    public void clearFile(String fileName){
        try {
            Path filePath = DATA_DIRECTORY.resolve(fileName);
            FileWriter fw = new FileWriter(filePath.toString(),false); //opening File in overwrite mode can clear its content
        } catch (Exception e) {
            System.out.println("Error while Clearing Files");
        }
    }
    private void updateStockPrice() {
        for(String stockSymbol : stocks.keySet()){
            BigDecimal latestPrice = readLatestPrice(stockSymbol);

            if(latestPrice!=null){
                stockPrices.put(stockSymbol, latestPrice);
            }
        }
    }
    public  BigDecimal readLatestPrice(String stockSymbol){
        try {
            Path filePath = DATA_DIRECTORY.resolve(stockSymbol + ".txt");
            FileReader fr = new FileReader(filePath.toString());
            BufferedReader br = new BufferedReader(fr);
            String line;
            String lastLine = null;
            while ((line=br.readLine()) != null) {
                lastLine=line;
            }
            if(lastLine==null){
                throw new RuntimeException("Price Not Found");
            }
            String[] lineArray = lastLine.split(",");
            BigDecimal price = new BigDecimal(lineArray[0].trim());
            br.close();
            return price;
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }
    public Map<String, BigDecimal> getStockPrices() {
        updateStockPrice();
        return Map.copyOf(stockPrices);
    }
}
