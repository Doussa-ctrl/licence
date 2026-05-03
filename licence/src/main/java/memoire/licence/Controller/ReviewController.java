package memoire.licence.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import memoire.licence.Service.ReviewService;
import memoire.licence.model.User;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // ✅ إضافة Review
    @PostMapping("/add/{productId}")
    public String addReview(@PathVariable Long productId,
                           @RequestParam String comment,
                           @RequestParam int rating,
                           HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/logincustomer";
        }

        reviewService.addReview(productId, comment, rating, user);

        return "redirect:/reviews/product/" + productId;
    }

    // ✅ عرض Reviews
    @GetMapping("/product/{productId}")
    public String showReviews(@PathVariable Long productId,
                             Model model,
                             HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !"Customer".equals(user.getRole())) {
            session.setAttribute("redirectAfterLogin", "/reviews/product/" + productId);
            return "redirect:/logincustomer";
        }

        model.addAttribute("reviews", reviewService.getProductReviews(productId));
        model.addAttribute("productId", productId);

        return "reviews";
    }
}