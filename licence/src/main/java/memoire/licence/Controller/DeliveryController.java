package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.DeliveryService;
import memoire.licence.model.Order;
import memoire.licence.model.User;

@Controller
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    // 📦 orders page
    @GetMapping("/orders")
    public String myOrders(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Delivery".equals(user.getRole())) {
            return "redirect:/lorem_management";
        }

        model.addAttribute("user", user); // مهم
        model.addAttribute("orders",
                service.getMyOrders(user.getId()));

        return "delivery_orders";
    }

    // 🔁 availability
  @PostMapping("/availability")
public String updateAvailability(@RequestParam boolean available,
                                 HttpSession session) {

    User user = (User) session.getAttribute("user");

    if (user == null) {
        return "redirect:/lorem_management"; // 🔥 يمنع 500
    }

    service.updateAvailability(user.getId(), available);

    user.setAvailable(available);
    session.setAttribute("user", user);

    return "redirect:/delivery/orders";
}

    // 🚚 deliver order
    @PostMapping("/deliver")
    public String deliver(@RequestParam Long orderId,
                          HttpSession session) {

        User user = (User) session.getAttribute("user");

        service.deliverOrder(orderId, user.getId());

        return "redirect:/delivery/orders";
    }
      @PostMapping("/start-transit")
    public String startTransit(@RequestParam Long orderId,
                               HttpSession session) {

        User user = (User) session.getAttribute("user");

        service.startTransit(orderId, user.getId());

        return "redirect:/delivery/orders";
    }
 @GetMapping("/order/{id}")
public String orderDetails(@PathVariable Long id,
                           HttpSession session,
                           Model model) {

    User user = (User) session.getAttribute("user");

    if (user == null || !"Delivery".equals(user.getRole())) {
        return "redirect:/login";
    }

    Order order = service.getOrderWithItems(id, user.getId());

    model.addAttribute("order", order);

    return "delivery_order_details";
}}