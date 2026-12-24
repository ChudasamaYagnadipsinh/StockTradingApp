import Helper.StockValueGenerator;
import Repository.StockRepository;
import Repository.TransactionRepository;
import Repository.UserRepository;
import Service.StockServiceImpl;
import Service.UserServiceImpl;
import Service.UserTransactionService;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Stock Trading app");
        UserRepository userRepository = new UserRepository();
        UserServiceImpl userService = new UserServiceImpl(userRepository);
        StockRepository stockRepository = new StockRepository();
        StockServiceImpl stockServiceImpl = new StockServiceImpl(stockRepository);
        TransactionRepository transactionRepository = new TransactionRepository();
        UserTransactionService transactionService = new UserTransactionService(transactionRepository, stockServiceImpl);

        stockRepository.clearAllFiles();
        StockValueGenerator stockValueGenerator = new StockValueGenerator();
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(3);
        executor.scheduleAtFixedRate(()-> stockValueGenerator.generateStockValues("TCS.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()-> stockValueGenerator.generateStockValues("RELIANCE.txt"),0,1, TimeUnit.SECONDS);
        executor.scheduleAtFixedRate(()-> stockValueGenerator.generateStockValues("INFY.txt"),0,1, TimeUnit.SECONDS);


        StockApplication app = new StockApplication(userService, stockServiceImpl,transactionService);
        app.start();
    }
}
