package Repository;

import Entity.Stock;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StockRepository {
    private final Map<String, Stock> stocks;
    private final Map<String, BigDecimal> stockPrices;
    private static final Path DATA_DIRECTORY =
            Path.of("src", "Data");
    private final Map<String, Object> fileLocks =
            new ConcurrentHashMap<>();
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
    private Object getFileLock(String fileName) {
        return fileLocks.computeIfAbsent(
                fileName, key -> new Object());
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
    public BigDecimal readLatestPrice(String stockSymbol) {

        String fileName = stockSymbol + ".txt";

        synchronized (getFileLock(fileName)) {

            Path filePath = DATA_DIRECTORY.resolve(fileName);
            try (RandomAccessFile raf =
                         new RandomAccessFile(filePath.toFile(), "r")) {

                long position = raf.length() - 1;
                while (position >= 0) {
                    raf.seek(position);
                    int character = raf.read();
                    if (character != '\n' && character != '\r') {
                        break;
                    }
                    position--;
                }

                if (position < 0) {
                    throw new IllegalStateException("Price Not Found");
                }
                while (position >= 0) {
                    raf.seek(position);
                    if (raf.read() == '\n') {
                        break;
                    }
                    position--;
                }
                raf.seek(position + 1);

                String lastLine = raf.readLine();

                String[] lineArray = lastLine.split(",", -1);

                BigDecimal price =
                        new BigDecimal(lineArray[0].trim());

                if (price.signum() <= 0) {
                    throw new IllegalStateException("Invalid stock price");
                }
                return price;

            } catch (IOException e) {
                throw new UncheckedIOException(
                        "Error reading stock price for " + stockSymbol, e);
            }
        }
    }
    public Map<String, BigDecimal> getStockPrices() {
        updateStockPrice();
        return Map.copyOf(stockPrices);
    }

    public void saveStockPricesToFile(String fileName,BigDecimal price){

        synchronized (getFileLock(fileName)) {
            try {
                Path filePath = DATA_DIRECTORY.resolve(fileName);
                FileWriter fw = new FileWriter(filePath.toString(), true);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write(price.toString() + "," + LocalDateTime.now().toString() + "\n");
                bw.close();
            } catch (Exception e) {
                System.out.println("Error while writing stock values.");
            }
        }
    }
}
