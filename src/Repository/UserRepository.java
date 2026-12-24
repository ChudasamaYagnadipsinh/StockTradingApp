package Repository;

import Entity.Portfolio;
import Entity.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private final List<User> users;
    public UserRepository() {
        users = new ArrayList<>();
        initializeUsers();
    }
    private void initializeUsers() {
        User user1 = new User(1,"Yagnadip","yagnadipsinh11@gmail.com","Yagnadip@11",new BigDecimal(20000));
        User user2 = new User(2,"Gopal","gopal11@gmail.com","Gopal@11",new BigDecimal(20000));
        User user3 = new User(3,"Prince","prince11@gmail.com","Prince@11",new BigDecimal(20000));

        users.add(user1);
        users.add(user2);
        users.add(user3);
    }
    public void addUser(User user) {
        users.add(user);
    }
    public Optional<User> getUser(String email,String password) {
        return Optional.ofNullable(users.stream().filter(u->u.getEmail().equals(email) && u.getPassword().equals(password)).findFirst().orElse(null));
    }
    public User getUserById(int id) {
        return users.stream().filter(u->u.getId()==id).findFirst().orElse(null);
    }
    public Portfolio getUserPortfolio(int userId){
        User user = getUserById(userId);
        Portfolio portfolio = user.getPortfolio();
        return portfolio;
    }
}

