package memoire.licence.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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
            .filter(User::isActive)
            .collect(Collectors.toList());
}
   public void deleteUser(Long id) {
    User user = userRepository.findById(id).orElseThrow();
    user.setActive(false); // كل المستخدمين بدون حذف حقيقي
    userRepository.save(user);
}
   public User addUser(User user) {

    // 🔥 التحقق إذا username موجود
    if (userRepository.existsByUsername(user.getUsername())) {
        return null;
    }

    user.setPassword(passwordEncoder.encode(user.getPassword()));

    user.setActive(true);

    return userRepository.save(user);
}
  public List<User> getUsersByRole(String role) {
    return userRepository.findByRoleAndActiveTrue(role);
}
 
public User login(String username, String password) {
    User user = userRepository.findByUsername(username);
    if (user != null
        && user.isActive()
        && passwordEncoder.matches(password, user.getPassword())
    ) {
        return user;
    }
    return null;
}

    
   @Autowired
private PasswordEncoder passwordEncoder;

public boolean register(User user) {

    if (userRepository.existsByUsername(user.getUsername())) {
        return false; // username موجود
    }

    user.setRole("Customer");
    user.setPassword(passwordEncoder.encode(user.getPassword()));

    userRepository.save(user);

    return true;
}

    
  
public User loginCustomer(String username, String password) {

    User user = userRepository.findByUsername(username);

    if (user != null &&
        passwordEncoder.matches(password, user.getPassword()) &&
        "Customer".equals(user.getRole())) {

        return user;
    }

    return null;
}
}