package Entity;

public class Stock {
    private final int stockId;
    private final String symbol;
    private final String companyName;
    private final String category;

    public Stock(int stockId, String symbol, String companyName, String category) {
        this.stockId = stockId;
        this.symbol = symbol;
        this.companyName = companyName;
        this.category = category;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCategory() {
        return category;
    }
}
