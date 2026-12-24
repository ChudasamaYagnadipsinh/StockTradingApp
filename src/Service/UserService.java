package Service;

import Entity.User;
import Repository.UserRepository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> userLogin(String email,String password) {
       return userRepository.getUser(email,password);
    }
}
