package memoire.licence.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.OrderService;
import memoire.licence.model.Order;
import memoire.licence.model.User;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String getAllOrders(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");
  if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/orders");
            return "redirect:/logincustomer";
        }
        List<Order> orders = orderService.getOrdersByUser(user);

        model.addAttribute("orders", orders);

        return "orders";
    }
    @GetMapping("/{id}")
public String getOrderDetails(@PathVariable Long id, Model model) {

    Order order = orderService.getOrderById(id);

    model.addAttribute("order", order);

    return "order-details";
}
}