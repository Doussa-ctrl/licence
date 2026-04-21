package memoire.licence.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.model.User;
import memoire.licence.Repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users except customers
    public List<User> getAllNonCustomerUsers() {
        return userRepository.findAll()
                .stream()
                .filter(u -> !Objects.equals(u.getRole(), "Customer"))
                .collect(Collectors.toList());
    }

    // Add new user
    public User addUser(User user) {
        return userRepository.save(user);
    }

    // Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public List<User> getUsersByRole(String role) {
    return userRepository.findByRole(role);
}
 
public User login(String username, String password) {

    User user = userRepository. findByUsername(username);

    if (user != null && user.getPassword().equals(password)) {
        return user;
    }

    return null;
}

    
    // Register
    public void register(User user) {
        user.setRole("Customer"); // 🔥 مهم
        userRepository.save(user);
    }

    // Login
    public User loginCustomer(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user != null &&
            user.getPassword().equals(password) &&
            "Customer".equals(user.getRole())) {

            return user;
        }

        return null;
    }
}