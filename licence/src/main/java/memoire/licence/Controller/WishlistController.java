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
//Add to Wishlist
  @PostMapping("/add-to-wishlist")
public String add(@RequestParam Long productId,
                  @RequestParam(required = false) String sex,
                  @RequestParam(required = false) Long brandId,
                  HttpSession session) {

    User user = (User) session.getAttribute("user");

   
if (user == null || !"Customer".equals(user.getRole())) {
   session.setAttribute("redirectAfterLogin",
                "/catalog?sex=" + sex + "&brandId=" + brandId);
    return "redirect:/logincustomer";
}
    wishlistService.addToWishlist(user, productId);

   
    return "redirect:/catalog?sex=" + sex + "&brandId=" + brandId;
}
// Wishlist Page
   @GetMapping("/wishlist")
public String wishlist(Model model, HttpSession session) {

    User user = (User) session.getAttribute("user");

  if (user == null || !"Customer".equals(user.getRole())) {
    session.setAttribute("redirectAfterLogin", "/wishlist");
    return "redirect:/logincustomer";
}
    model.addAttribute("wishlist", wishlistService.getWishlist(user));

    return "wishlist";
}
 // Remove from Wishlist 
    @PostMapping("/remove-from-wishlist")
public String remove(@RequestParam Long productId, HttpSession session) {

    User user = (User) session.getAttribute("user");
if (user == null || !"Customer".equals(user.getRole())) {
   session.setAttribute("redirectAfterLogin",
                "/wishlist");
    return "redirect:/logincustomer";
}
   
    wishlistService.remove(user, productId);

    return "redirect:/wishlist";
}}
