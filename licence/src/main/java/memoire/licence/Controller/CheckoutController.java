package memoire.licence.Controller;

import memoire.licence.Service.OrderService;

import memoire.licence.model.User;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;


   
   @Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String checkout() {
        return "checkout";
    }

  @PostMapping("/place")
public String placeOrder(@RequestParam String fullName,
                         @RequestParam String phone,
                         @RequestParam String address,
                         @RequestParam String paymentMethod,
                         HttpSession session,
                         Model model) {

    User user = (User) session.getAttribute("user");

    if (user == null) {
        return "redirect:/logincustomer";
    }

     try {

        // 🟢 CASH
        if(paymentMethod.equals("CASH")) {

            orderService.placeOrder(
                user, fullName, phone, address, "CASH");

            return "redirect:/checkout/order/success";
        }
      

   
    } catch (RuntimeException e) {

        model.addAttribute("error", e.getMessage());
        return "checkout";
    }

    return "redirect:/checkout";
}

     @GetMapping("/order/success")
    public String success() {
        return "success";
    }
}