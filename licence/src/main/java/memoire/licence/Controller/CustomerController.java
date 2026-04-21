package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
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

    // 🟢 HOME
    @GetMapping("/lorem")
    public String home() {
        return "home";
    }

    // 🟢 LOGIN PAGE
    @GetMapping("/logincustomer")
    public String loginPage(HttpSession session) {

        if (session.getAttribute("user") != null) {
            return "redirect:/lorem"; // 🔥 ما يرجعش للوغين
        }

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

        // 🔁 يرجع للصفحة المطلوبة
        String redirect = (String) session.getAttribute("redirectAfterLogin");

        if (redirect != null) {
            session.removeAttribute("redirectAfterLogin");
            return "redirect:" + redirect;
        }

        return "redirect:/lorem";
    }

    // 🟢 REGISTER PAGE
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // 📝 REGISTER
    @PostMapping("/register")
    public String register(@ModelAttribute User user) {

        service.register(user);

        return "redirect:/logincustomer";
    }

    // 🚪 LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/lorem";
    }

    // 🔒 CART
    @GetMapping("/cart")
    public String cart(HttpSession session) {

        if (session.getAttribute("user") == null) {
            session.setAttribute("redirectAfterLogin", "/cart");
            return "redirect:/logincustomer";
        }

        return "cart";
    }
    
    
   
    
   
     // 🔒 WISHLIST
    @GetMapping("/orders")
    public String orders(HttpSession session) {

        if (session.getAttribute("user") == null) {
            session.setAttribute("redirectAfterLogin", "/orders");
            return "redirect:/logincustomer";
        }

        return "orders";
    }
     // 🔒 WISHLIST
    @GetMapping("/profile")
    public String profile(HttpSession session) {

        if (session.getAttribute("user") == null) {
            session.setAttribute("redirectAfterLogin", "/profile");
            return "redirect:/logincustomer";
        }

        return "profile";
    }
     // 🔒 WISHLIST
    @GetMapping("/reviews")
    public String review(HttpSession session) {

        if (session.getAttribute("user") == null) {
            session.setAttribute("redirectAfterLogin", "/reviews");
            return "redirect:/logincustomer";
        }

        return "reviews";
    }

    
}