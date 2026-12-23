import Repository.TransactionRepository;
import Service.StockServiceImpl;
import Service.UserService;
import Service.UserTransactionService;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Stock Trading app");
        UserService userService = new UserService();
        StockServiceImpl stockServiceImpl = new StockServiceImpl();
        TransactionRepository transactionRepository = new TransactionRepository();
        UserTransactionService transactionService = new UserTransactionService(transactionRepository,userService, stockServiceImpl);

        stockServiceImpl.clearAllFiles();
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(3);
        executor.scheduleAtFixedRate(()-> stockServiceImpl.GenerateStockValues("TCS.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()-> stockServiceImpl.GenerateStockValues("RELIANCE.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()-> stockServiceImpl.GenerateStockValues("INFY.txt"),0,1, TimeUnit.SECONDS);

        StockApplication app = new StockApplication(userService, stockServiceImpl,transactionService);
        app.start();
    }
}
