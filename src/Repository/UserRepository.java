package Repository;

import Entity.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private final Map<String, User> users;
    public UserRepository() {
        users = new HashMap<>();
        initializeUsers();
    }
    private void initializeUsers() {
        User user1 = new User(1,"Yagnadip","yagnadipsinh11@gmail.com","Yagnadip@11",new BigDecimal(20000));
        User user2 = new User(2,"Gopal","gopal11@gmail.com","Gopal@11",new BigDecimal(20000));
        User user3 = new User(3,"Prince","prince11@gmail.com","Prince@11",new BigDecimal(20000));

        users.put(user1.getEmail(), user1);
        users.put(user2.getEmail(), user2);
        users.put(user3.getEmail(), user3);
    }
    public void addUser(User user) {
        users.put(user.getEmail(), user);
    }
    public Optional<User> getUser(String email,String password) {
        return Optional.ofNullable(users.get(email)).filter(user -> user.getPassword().equals(password));
    }
}
