import Entity.Portfolio;
import Entity.Stock;
import Entity.Transaction;
import Entity.User;
import Service.StockServiceImpl;
import Service.TransactionService;
import Service.UserService;
import Service.UserTransactionService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class StockApplication {
    Scanner sc = new Scanner(System.in);
    private UserService userService;
    private StockServiceImpl stockServiceImpl;
    private TransactionService transactionService;
    private User logedInUser;

    public StockApplication(UserService userService, StockServiceImpl stockService, UserTransactionService transactionService) {
        this.userService = userService;
        this.stockServiceImpl = stockService;
        this.transactionService = transactionService;
    }

    public void start() {
        clearScreen();
        while (true) {
            System.out.println("1.Login");
            System.out.println("2.Exit");
            System.out.print("Enter your choice : ");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    handleLogin();
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Enter valid choice");
            }
        }
    }

    public void handleLogin() {
        clearScreen();
        while (true) {
            System.out.print("Enter your email    : ");
            String email = sc.nextLine();
            System.out.print("Enter your password : ");
            String password = sc.nextLine();
            Optional<User> user = userService.userLogin(email, password);

            if (user.isPresent()) {
                logedInUser = user.get();
                showUserPortfolio();
                return;
            } else {
                System.out.println("Invalid email or password");
            }
        }
    }

    public void showUserPortfolio() {
        clearScreen();

            Portfolio userPortfolio = logedInUser.getPortfolio();

            System.out.println("\n---------- User Portfolio ----------\n");

            System.out.printf("%-8s : %s%n", "Name", logedInUser.getName());
            System.out.printf("%-8s : %s%n", "Funds", userPortfolio.getAvailableFund());

            System.out.println("\nHoldings:\n");

            Map<String, Integer> holdings = userPortfolio.getHoldings();

            if (holdings.isEmpty()) {
                System.out.println("No Holdings Yet");
            } else {
                System.out.printf("%-15s %10s%n", "Stock", "Quantity");

                for (Map.Entry<String, Integer> holding : holdings.entrySet()) {
                    System.out.printf("%-15s %10d%n",
                            holding.getKey(), holding.getValue());
                }
            }

            System.out.println("\n1. Market");
            System.out.println("2. View Transactions");
            System.out.println("3. Increase Funds");
            System.out.println("4. Back");

            System.out.print("\nEnter your choice : ");
        while (true) {
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showMarket();
                    break;
                case 2:
                    showTransaction();
                    break;
                case 3:
                    increaseFunds();
                case 4:
                    handleLogout();
                    break;
                default:
                    System.out.print("Enter Valid choice : ");
            }
        }


    }

    public void showMarket() {
        clearScreen();
        Map<String, Stock> stocks = stockServiceImpl.getAllstocks();
        Map<String, BigDecimal> stockPrices = stockServiceImpl.getAllstockPrices();

        System.out.println("\n---------- Stock Market ----------\n");

        System.out.printf("%-15s %12s%n", "Stock", "Price");

        for (Map.Entry<String, BigDecimal> stockPrice : stockPrices.entrySet()) {
            System.out.printf("%-15s %12.2f%n",
                    stockPrice.getKey(), stockPrice.getValue());
        }
        System.out.println("\n1. TCS");
        System.out.println("2. RELIANCE");
        System.out.println("3. INFY");
        System.out.println("0. Back");
        System.out.print("\nEnter choice to view stock details : ");
        while (true) {

            int choice = sc.nextInt();

            switch (choice) {
                case 0:
                    showUserPortfolio();
                case 1:
                    showStockDetails("TCS");
                case 2:
                    showStockDetails("RELIANCE");
                case 3:
                    showStockDetails("INFY");
                default:
                    System.out.print("Enter valid choice : ");
            }
        }

    }

    public void showStockDetails(String stockSymbol)  {
        clearScreen();
        Stock stock = stockServiceImpl.getStock(stockSymbol);
        BigDecimal stockPrice = stockServiceImpl.getStockPrice(stockSymbol);
        System.out.println("\n---------- Stock Details ----------\n");

        System.out.printf("%-15s : %s%n", "Stock Symbol", stockSymbol);
        System.out.printf("%-15s : %s%n", "Company", stock.getCompanyName());
        System.out.printf("%-15s : %s%n", "Category", stock.getCategory());
        System.out.printf("%-15s : %.2f%n", "Stock Price", stockPrice);

        System.out.println("\n1. BUY");
        System.out.println("2. SELL");
        System.out.println("0. EXIT");

        System.out.print("\nEnter your choice : ");

        while (true) {
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    handlePurchase(stockSymbol, stockPrice);
                case 2:
                    handleSell(stockSymbol, stockPrice);
                case 0:
                    showMarket();
                    break;
                default:
                    System.out.print("Enter Valid Choice : ");
            }
        }
    }

    public void showTransaction() {
        clearScreen();
        List<Transaction> userTransactions = transactionService.getTransactionsByUserId(logedInUser.getId());

        if(userTransactions.isEmpty()) {
            System.out.println("No Transactions Yet");
        }else {
            System.out.printf("%-5s %-15s %-10s %10s %15s   %-25s%n",
                    "No", "Stock", "Type", "Quantity", "Amount", "Date");

            int i = 1;

            for (Transaction transaction : userTransactions) {
                System.out.printf("%-5d %-15s %-10s %10d %15s   %-25s%n",
                        i++,
                        transaction.getStock().getSymbol(),
                        transaction.getTransactionType(),
                        transaction.getStockQuantity(),
                        transaction.getTransactionAmount(),
                        transaction.getTransactionDate());
            }
        }

        System.out.println("\n");
        System.out.print("Enter 0 for Previous menu : ");
        while (true) {
            int choice = sc.nextInt();
            if (choice == 0)
                showUserPortfolio();
            else
                System.out.print("Enter valid choice : ");
        }
    }

    public void increaseFunds() {
        while (true) {
            try {
                System.out.print("Enter amount You want to Add OR zero(0) FOR BACK: ");
                BigDecimal amount = sc.nextBigDecimal();

                if (amount.compareTo(BigDecimal.ZERO) == 0) {
                    showUserPortfolio();
                }
                System.out.print("Confirm (Y) : ");
                char isConfirm = sc.next().charAt(0);

                if (isConfirm == 'Y') {
                    boolean isFundsAdded = transactionService.increaseAvailabaleFunds(amount, logedInUser);
                    if (isFundsAdded) {
                        showUserPortfolio();
                    } else {
                        System.out.println("Funds not added please try again");
                    }
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

    }

    public void handleLogout() {
        logedInUser = null;
        start();
    }

    public void handlePurchase(String stockSymbol, BigDecimal stockPrice) {
        clearScreen();
        while (true) {
            int stockQuantity = 0;
            System.out.println("Enter stock quantity OR Zero to go Back: ");
            stockQuantity = sc.nextInt();
            if (stockQuantity == 0) {
                showMarket();
            }

            try {
                boolean isTransactionSuccessfull = transactionService.buyStock(stockSymbol, stockPrice, stockQuantity, logedInUser);
                if (isTransactionSuccessfull) {
                    System.out.println("Stock has been successfully purchased");
                    showMarket();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void handleSell(String stockSymbol, BigDecimal stockPrice) {
        clearScreen();
        while (true) {
            int quantity = 0;
            System.out.print("Enter stock quantity OR Zero to go Back: ");
            quantity = sc.nextInt();
            if (quantity == 0) {
                showMarket();
            }

            try {
                boolean isTransactionSuccessfull = transactionService.sellStock(stockSymbol, stockPrice, quantity, logedInUser);
                if (isTransactionSuccessfull) {
                    System.out.println("Stock has been successfully sold");
                    showMarket();
                } else {
                    throw new RuntimeException("Unable to sell stock");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
