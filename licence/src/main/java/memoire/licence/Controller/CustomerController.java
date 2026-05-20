package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.UserService;
import memoire.licence.model.User;

@Controller
public class CustomerController {

    @Autowired
    private UserService service;

    // 🟢 HOME Page
    @GetMapping("/lorem")
    public String home() {
        return "home";
    }

    // About Page
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // Contact Page
    @GetMapping("/contact")
    public String contact() {
        return ("contact");
    }

    // 🟢 LOGIN PAGE
    @GetMapping("/logincustomer")
    public String loginPageCustomer(HttpSession session) {
        return "logincustomer";
    }

    // 🔐 LOGIN
    @PostMapping("/logincustomer")
    public String login(@RequestParam String username,
            @RequestParam String password,
            HttpSession session) {

        User user = service.loginCustomer(username, password);

        if (user == null) {
            return "logincustomer";
        }

        session.setAttribute("user", user);

       
        String redirect = (String) session.getAttribute("redirectAfterLogin");

        session.removeAttribute("redirectAfterLogin");
        return "redirect:" + redirect;

    }

    // 🟢 REGISTER PAGE customer
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // 📝 REGISTER customer
   @PostMapping("/register")
public String register(@ModelAttribute User user, Model model) {

    boolean success = service.register(user);

    if (!success) {
        model.addAttribute("error", "Username already exists!");
        return "register";
    }

    return "redirect:/logincustomer";
}
@GetMapping("/logout")
public String logout(HttpSession session) {

    session.invalidate(); // 🔥 يمسح كل بيانات المستخدم

    return "redirect:/lorem";
}
}