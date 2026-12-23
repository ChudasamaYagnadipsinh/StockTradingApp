import Entity.Portfolio;
import Entity.Stock;
import Entity.Transaction;
import Entity.User;
import Service.StockService;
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
    private StockService stockService;
    private TransactionService transactionService;
    private  User logedInUser;
    public StockApplication(UserService userService, StockService stockService, UserTransactionService transactionService) {
        this.userService = userService;
        this.stockService = stockService;
        this.transactionService = transactionService;
    }
    public void start(){
        while(true){
            System.out.println("1.Login");
            System.out.println("2.Exit");
            System.out.println("Enter your choice");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            switch (choice){
                case 1:handleLogin();
                break;
                case 2:return;
                default:
                    System.out.println("Enter valid choice");
            }
        }
    }
    public void handleLogin(){
        while(true) {
            System.out.print("Enter your email : ");
            String email = sc.nextLine();
            System.out.print("Enter your password : ");
            String password = sc.nextLine();
            Optional<User> user = userService.userLogin(email, password);

            if(user.isPresent()){
                logedInUser = user.get();
                showUserPortfolio();
                return;
            }else{
                System.out.println("Invalid email or password");
            }
        }
    }

    public void showUserPortfolio(){
        while(true) {
            Portfolio userPortfolio = logedInUser.getPortfolio();
            System.out.println("\t\t\t\t---------------------User Portfolio ---------------------");
            System.out.println("Name : " + logedInUser.getName() + "\t\t\t\t\t\t\t\t Funds : " + userPortfolio.getAvailableFund());
            System.out.println("\t\t\t\t\t\t\t---------------------Holdings ---------------------");
            Map<String, Integer> holdings = userPortfolio.getHoldings();

            System.out.println("\t\t\tStock\t\tQuantity\t\t");
            for (Map.Entry<String, Integer> holding : holdings.entrySet()) {
                System.out.println("\t\t\t"+holding.getKey() + "\t\t" + holding.getValue() + "\t\t");
            }

            System.out.println("\t\t\t\t\t\t\t\t---------------------------------------------");
            System.out.println("1.Market ");
            System.out.println("2.View Transactions");
            System.out.println("3.Increase Funds");
            System.out.println("4.Back ");
            System.out.print("\t\tEnter your choice : ");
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
                    System.out.println("Invalid choice");
            }
        }


    }
    public void showMarket(){
        Map<String, Stock> stocks = stockService.getAllstocks();
        Map<String, BigDecimal> stockPrices = stockService.getAllstockPrices();


        for(Map.Entry<String, BigDecimal> stockPrice : stockPrices.entrySet()){
            System.out.println("\t\t\t"+stockPrice.getKey()+"\t\t\t"+stockPrice.getValue());
        }

        System.out.print("Enter choice for Get details of Stock or 0 for Back: ");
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
        }

    }

    public void showStockDetails(String stockSymbol){
        Stock stock = stockService.getStock(stockSymbol);
        BigDecimal stockPrice = stockService.getStockPrice(stockSymbol);

        System.out.println("Stock Symbol : "+stockSymbol);
        System.out.println("Company : "+stock.getCompanyName());
        System.out.println("Category :  "+stock.getCategory());
        System.out.println("Stock Price : "+stockPrice);

        System.out.println("1.BUY\t\t2.SELL\t\t0.EXIT");
        System.out.println("Enter your choice : ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                handlePurchase(stockSymbol,stockPrice);
            case 2:
                handleSell(stockSymbol,stockPrice);
            case 0:
                showMarket();
                break;
        }
    }
    public void showTransaction(){
        List<Transaction> userTransactions = transactionService.getTransactionsByUserId(logedInUser.getId());

        System.out.println("\t\tNo\t\tStock\t\tType\t\tQuantity\t\tAmount\t\tDate");
        int i=1;
        for(Transaction transaction : userTransactions){
            System.out.println("\t\t"+(i++)+"\t\t"+transaction.getStock().getSymbol()+"\t\t"+
                    transaction.getTransactionType()+"\t\t"+ transaction.getStockQuantity()+
                    "\t\t"+transaction.getTransactionAmount() +"\t\t"+transaction.getTransactionDate());
        }

        System.out.println("\n");
        System.out.print("Enter 0 for Previous menu : ");
        while(true) {
            int choice = sc.nextInt();
            if (choice == 0)
                showUserPortfolio();
            else
                System.out.print("Enter valid choice : ");
        }
    }

    public void increaseFunds(){
        while(true) {
            try{
                System.out.print("Enter amount You want to Add OR zero(0) FOR BACK: ");
                BigDecimal amount = sc.nextBigDecimal();

                if(amount.compareTo(BigDecimal.ZERO)==0){
                    showUserPortfolio();
                }
                System.out.print("Confirm (Y) : ");
                char isConfirm = sc.next().charAt(0);

                if(isConfirm == 'Y') {
                    boolean isFundsAdded = transactionService.increaseAvailabaleFunds(amount, logedInUser);
                    if(isFundsAdded){
                        showUserPortfolio();
                    }else{
                        System.out.println("Funds not added please try again");
                    }
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

    }
    public void handleLogout(){
        logedInUser = null;
        start();
    }

    public void handlePurchase(String stockSymbol,BigDecimal stockPrice){

        while(true) {
            int stockQuantity = 0;
            System.out.println("Enter stock quantity OR Zero to go Back: ");
            stockQuantity = sc.nextInt();
            if(stockQuantity==0){
                showUserPortfolio();
            }

            try{
               boolean isTransactionSuccessfull =  transactionService.buyStock(stockSymbol,stockPrice,stockQuantity,logedInUser);
               if(isTransactionSuccessfull){
                   System.out.println("Stock has been successfully purchased");
                   showMarket();
               }
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
    public void handleSell(String stockSymbol,BigDecimal stockPrice){
        while(true){
            int quantity = 0;
            System.out.print("Enter stock quantity OR Zero to go Back: ");
            quantity = sc.nextInt();
            if(quantity==0){
                showUserPortfolio();
            }

            try{
              boolean isTransactionSuccessfull=  transactionService.sellStock(stockSymbol,stockPrice,quantity,logedInUser);
              if(isTransactionSuccessfull){
                  System.out.println("Stock has been successfully sold");
                  showMarket();
              }else{
                  throw new RuntimeException("Unable to sell stock");
              }
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
