import Repository.TransactionRepository;
import Service.StockService;
import Service.TransactionService;
import Service.UserService;
import Service.UserTransactionService;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Stock Trading app");
        UserService userService = new UserService();
        StockService stockService = new StockService();
        TransactionRepository transactionRepository = new TransactionRepository();
        UserTransactionService transactionService = new UserTransactionService(transactionRepository,userService,stockService);

        stockService.clearAllFiles();
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(3);
        executor.scheduleAtFixedRate(()->stockService.GenerateStockValues("TCS.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()->stockService.GenerateStockValues("RELIANCE.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()->stockService.GenerateStockValues("INFY.txt"),0,1, TimeUnit.SECONDS);

        StockApplication app = new StockApplication(userService,stockService,transactionService);
        app.start();
    }
}
