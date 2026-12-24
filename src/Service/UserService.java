package Service;

import Entity.User;

import java.util.Optional;

public interface UserService {
    public Optional<User> userLogin(String email, String password);
}
