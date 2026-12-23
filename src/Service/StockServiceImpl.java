package Service;

import Entity.Stock;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class StockServiceImpl implements StockService {
    Map<String, Stock> stocks;

    Map<String, BigDecimal> stockPrices;
    private static final Path DATA_DIRECTORY =
            Path.of("src", "Data");
    public StockServiceImpl() {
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

    @Override
    public Map<String,Stock> getAllstocks(){
        return Map.copyOf(stocks);
    }

    @Override
    public Map<String, BigDecimal> getAllstockPrices(){
        updateStockPrice();
        return Map.copyOf(stockPrices);
    }

    @Override
    public BigDecimal getStockPrice(String stockSymbol){
        updateStockPrice();
        return stockPrices.get(stockSymbol);
    }

    @Override
    public Stock getStock(String stockSymbol){
        return  stocks.get(stockSymbol);
    }
    private void updateStockPrice() {
        for(String stockSymbol : stocks.keySet()){
            BigDecimal latestPrice = readLatestPrice(stockSymbol);

            if(latestPrice!=null){
                stockPrices.put(stockSymbol, latestPrice);
            }
        }
    }

    private BigDecimal readLatestPrice(String stockSymbol){
        try {
            Path filePath = DATA_DIRECTORY.resolve(stockSymbol + ".txt");
            FileReader fr = new FileReader(filePath.toString());
            BufferedReader br = new BufferedReader(fr);
            String line;
            String lastLine = null;
            while ((line=br.readLine()) != null) {
                lastLine=line;
            }
            String[] lineArray = lastLine.split(",");
            BigDecimal price = new BigDecimal(lineArray[0].trim());
            br.close();
            return price;
        } catch (Exception e) {
            System.err.println("Error while reading stock prices.");
        }
        return null;
    }

    @Override
    public void GenerateStockValues(String fileName){
        try {
            Path filePath = DATA_DIRECTORY.resolve(fileName);
            FileWriter fw = new FileWriter(filePath.toString(),true);
            BufferedWriter bw =  new BufferedWriter(fw);

            double min = 100.0;
            double max = 1000.0;
            double randomDouble = min + (Math.random() * (max - min));
            BigDecimal randomPrice = BigDecimal.valueOf(randomDouble)
                    .setScale(2, RoundingMode.HALF_UP);
            bw.write(randomPrice.toString()+","+LocalDateTime.now().toString()+"\n");
            bw.close();
        }catch (Exception e){
            System.out.println("Error while writing stock values.");
        }
    }

    @Override
    public void clearAllFiles(){
        for(String stockSymbol : stocks.keySet()){
            String fileName = stockSymbol + ".txt";
            clearFile(fileName);
        }
    }
    private void clearFile(String fileName){
        try {
            Path filePath = DATA_DIRECTORY.resolve(fileName);
            FileWriter fw = new FileWriter(filePath.toString(),false); //opening File in overwrite mode can clear its content
        } catch (Exception e) {
            System.out.println("Error while Clearing Files");
        }
    }

}
