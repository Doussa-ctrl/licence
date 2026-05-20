package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import memoire.licence.Service.AdminOrderService;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private AdminOrderService service;

    @GetMapping("/pending")
    public String pending(Model model) {
        model.addAttribute("orders", service.getPendingOrders());
        model.addAttribute("deliveryList", service.getAvailableDelivery());
        return "pending";
    }

    @GetMapping("/active")
    public String active(Model model) {
        model.addAttribute("orders", service.getActiveOrders());
        return "active";
    }

    @GetMapping("/delivered")
    public String delivered(Model model) {
        model.addAttribute("orders", service.getDeliveredOrders());
        return "delivered";
    }

    @PostMapping("/assign")
    public String assign(@RequestParam Long orderId,
                         @RequestParam Long deliveryId) {

        service.assignOrder(orderId, deliveryId);

        return "redirect:/admin/orders/pending";
    }
    @PostMapping("/delete")
public String deleteOrder(@RequestParam Long id)
{
    service.deleteOrder(id);

    return "redirect:/admin/orders/pending";
}
}