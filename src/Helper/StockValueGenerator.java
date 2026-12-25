package Helper;

import Repository.StockRepository;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class StockValueGenerator {
    StockRepository stockRepository;
    public StockValueGenerator(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public void generateStockValues(String fileName){
            double min = 100.0;
            double max = 1000.0;
            double randomDouble = min + (Math.random() * (max - min));
            BigDecimal randomPrice = BigDecimal.valueOf(randomDouble)
                    .setScale(2, RoundingMode.HALF_UP);
            stockRepository.saveStockPricesToFile(fileName, randomPrice);
    }
}
