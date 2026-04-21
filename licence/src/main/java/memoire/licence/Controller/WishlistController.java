package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.WishlistService;

import memoire.licence.model.User;

@Controller
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

  @PostMapping("/add-to-wishlist")
public String add(@RequestParam Long productId,
                  @RequestParam(required = false) String sex,
                  @RequestParam(required = false) Long brandId,
                  HttpSession session) {

    User user = (User) session.getAttribute("user");

    if (user == null) {
        return "redirect:/logincustomer";
    }

    wishlistService.addToWishlist(user, productId);

    // ✅ نرجعو بنفس الفيلتر
    return "redirect:/catalog?sex=" + sex + "&brandId=" + brandId;
}

   @GetMapping("/wishlist")
public String wishlist(Model model, HttpSession session) {

    User user = (User) session.getAttribute("user");

    if (user == null) {
        session.setAttribute("redirectAfterLogin", "/wishlist"); // ✅ الحل هنا
        return "redirect:/logincustomer";
    }

    model.addAttribute("wishlist", wishlistService.getWishlist(user));

    return "wishlist";
}

    @PostMapping("/remove-from-wishlist")
public String remove(@RequestParam Long productId, HttpSession session) {

    User user = (User) session.getAttribute("user");

    if (user == null) {
        return "redirect:/logincustomer";
    }

    wishlistService.remove(user, productId);

    return "redirect:/wishlist";
}}
