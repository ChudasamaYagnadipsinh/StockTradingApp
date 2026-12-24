package Helper;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class StockValueGenerator {
    private static final Path DATA_DIRECTORY =
            Path.of("src", "Data");

    public void generateStockValues(String fileName){
        try {
            Path filePath = DATA_DIRECTORY.resolve(fileName);
            FileWriter fw = new FileWriter(filePath.toString(),true);
            BufferedWriter bw =  new BufferedWriter(fw);

            double min = 100.0;
            double max = 1000.0;
            double randomDouble = min + (Math.random() * (max - min));
            BigDecimal randomPrice = BigDecimal.valueOf(randomDouble)
                    .setScale(2, RoundingMode.HALF_UP);
            bw.write(randomPrice.toString()+","+ LocalDateTime.now().toString()+"\n");
            bw.close();
        }catch (Exception e){
            System.out.println("Error while writing stock values.");
        }
    }
}
