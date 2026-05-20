package memoire.licence.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import memoire.licence.model.User;
import memoire.licence.Service.UserService;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    // Dashboard page
    @GetMapping("/admin/dashboard")
    public String dashboard() {
        return "dashboard"; // Thymeleaf template
    }

    // Users management page
    @GetMapping("/users")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllNonCustomerUsers());
        return "users"; // Thymeleaf template
    }

    // Add user
   @PostMapping("/users")
public String addUser(User user, Model model) {

    User savedUser = userService.addUser(user);

    if (savedUser == null) {

        model.addAttribute("error", "Username already exists!");

        return "users";
    }

    return "redirect:/users";
}

    // Delete user
    @PostMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
   @GetMapping("/users/filter")
public String filterUsers(@RequestParam(required = false) String role, Model model) {

    List<User> users;

    if (role == null || role.isEmpty()) {
        users = userService.getAllNonCustomerUsers();
    } else {
        users = userService.getUsersByRole(role);
    }

    // 🟢 هنا تضيفيها
    model.addAttribute("selectedRole", role);

    model.addAttribute("users", users);
    return "users";
}
}