package Service;

import Entity.Portfolio;
import Entity.User;
import Repository.UserRepository;
import java.util.Optional;
import java.util.OptionalInt;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public Optional<User> userLogin(String email,String password) {
       return userRepository.getUser(email,password);
    }
}
