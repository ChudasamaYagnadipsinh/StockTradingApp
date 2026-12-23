package Entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private Portfolio portfolio;

    public User(int id, String name, String email, String password,BigDecimal availableFund) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.portfolio = new Portfolio(availableFund);
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public Portfolio getPortfolio() {
        return portfolio;
    }

}
