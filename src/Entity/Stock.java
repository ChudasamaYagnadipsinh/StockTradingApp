package Entity;

public class Stock {
    public int stockId;
    public String symbol;
    public String companyName;
    public String category;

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
