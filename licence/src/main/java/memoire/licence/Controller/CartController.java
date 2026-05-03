package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.CartService;
import memoire.licence.model.User;

@Controller
@RequestMapping("/cart") // 🔥 مهم لتنظيم الروابط
public class CartController {

    @Autowired
    private CartService cartService;

    // 🟦 عرض الكارت
    @GetMapping
    public String cart(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/cart");
            return "redirect:/logincustomer";
        }

        model.addAttribute("cart", cartService.getCart(user));
        model.addAttribute("total", cartService.getCartTotal(user));

        return "cart";
    }

    // 🟩 إضافة
    @PostMapping("/add")
    public String add(@RequestParam Long productId, @RequestParam(required = false) String sex,
                  @RequestParam(required = false) Long brandId, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole()))
        {
           session.setAttribute("redirectAfterLogin",
                "/catalog?sex=" + sex + "&brandId=" + brandId);
            return  "redirect:/logincustomer";
        }

        cartService.addToCart(user, productId);

        return "redirect:/catalog?sex=" + sex + "&brandId=" + brandId;
    }

    // 🟥 حذف
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/cart");
            return "redirect:/logincustomer";
        }

        cartService.removeItem(id);

        return "redirect:/cart";
    }

    // 🟨 زيادة
    @PostMapping("/increase")
    public String increase(@RequestParam Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/cart");
            return "redirect:/logincustomer";
        }

        cartService.increase(id);

        return "redirect:/cart";
    }

    // 🟧 نقصان
    @PostMapping("/decrease")
    public String decrease(@RequestParam Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/cart");
            return "redirect:/logincustomer";
        }

        cartService.decrease(id);

        return "redirect:/cart";
    }
}