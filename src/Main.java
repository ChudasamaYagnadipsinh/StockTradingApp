import Helper.StockValueGenerator;
import Repository.StockRepository;
import Repository.TransactionRepository;
import Repository.UserRepository;
import Service.PortfolioServiceImpl;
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
        PortfolioServiceImpl portfolioService = new PortfolioServiceImpl(userRepository);
        UserTransactionService transactionService = new UserTransactionService(transactionRepository, stockServiceImpl,portfolioService);

        stockRepository.clearAllFiles();
        StockValueGenerator stockValueGenerator = new StockValueGenerator(stockRepository);

        ScheduledExecutorService executor = Executors.newScheduledThreadPool(3);
        stockRepository.getAllStocks().keySet().forEach((stockSymbol) -> {
                    executor.scheduleAtFixedRate(() -> stockValueGenerator.generateStockValues(stockSymbol+".txt"), 0, 1, TimeUnit.SECONDS);
                });

        StockApplication app = new StockApplication(userService, stockServiceImpl,transactionService,portfolioService);
        try {
            app.start();
        }finally {
            executor.shutdown();
        }
    }
}
