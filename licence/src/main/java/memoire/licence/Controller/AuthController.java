package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.UserService;
import memoire.licence.model.User;

@Controller
public class AuthController {

    @Autowired
    private UserService service;

    @GetMapping("/lorem_management")
    public String loginPage() {
        return "login_managers";
    }

    @PostMapping("/lorem_management")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {

        User user = service.login(username, password);

        if (user == null) {
            return "login_managers";
        }

        session.setAttribute("user", user);

        // 🔥 التوجيه حسب الدور
        switch (user.getRole()) {

            case "Admin":
                return "redirect:/admin/dashboard";

            case "Marketing Manager":
                return "redirect:/marketingmanager/dashboard";

            case "Catalog Manager":
                return "redirect:/catalogmanager/dashboard";

            case "Delivery":
                return "redirect:/delivery/orders";

            default:
                return "redirect:/lorem_management";
        }
    }
}