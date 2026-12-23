package Service;

import Entity.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserService {
    Map<String, User> users = new HashMap<>();

    public UserService() {
        User user1 = new User(1,"Yagnadip","yagnadipsinh11@gmail.com","Yagnadip@11",new BigDecimal(20000));
        User user2 = new User(2,"Gopal","gopal11@gmail.com","Gopal@11",new BigDecimal(20000));
        User user3 = new User(3,"Prince","prince11@gmail.com","Prince@11",new BigDecimal(20000));

        users.put(user1.getEmail(), user1);
        users.put(user2.getEmail(), user2);
        users.put(user3.getEmail(), user3);
    }

    public Optional<User> userLogin(String email,String password) {
       Optional<User> user = Optional.ofNullable(users.get(email)).filter((u)->u.getPassword().equals(password));
       return user;
    }
}
