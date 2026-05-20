package memoire.licence.Controller;

import java.io.IOException;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;

import memoire.licence.Service.MarketingService1;
import memoire.licence.model.Product;
import memoire.licence.model.User;

@Controller
public class MarketingController {

    @Autowired
    private MarketingService1 marketingService;

    // =========================
    // 🟢 PAGE 1: PRODUCTS TO COMPLETE
    // =========================
    @GetMapping("/marketingmanager/dashboard")
    public String showProductsWithoutImage(Model model) {
        model.addAttribute("products",
                marketingService.getProductsWithoutImage());
        return "marketing-products";
    }
    @PostMapping("/marketingmanager/dashboard/add-media")
public String addMedia(
        @RequestParam long id,
        @RequestParam("img") MultipartFile img,
        @RequestParam("imgcata") MultipartFile imgcata,
        @RequestParam("file3D") MultipartFile file3D,
        @RequestParam("description") String description) throws IOException {

    marketingService.addMedia(id, img, imgcata, file3D, description);

    return "redirect:/marketingmanager/dashboard";
}
   @GetMapping("/marketing/products/with-image")
public String showProductsWithImage(
        @RequestParam(required = false) String sex,
        @RequestParam(required = false) Long brandId,
        Model model) {

    model.addAttribute("products",
            marketingService.getProductsWithImageFiltered(sex, brandId));

    model.addAttribute("sexList", marketingService.getAllSex());
    model.addAttribute("brands", marketingService.getBrandsBySex(sex));

    model.addAttribute("selectedSex", sex);
    model.addAttribute("selectedBrand", brandId);

    return "marketing-products1";
}

    // =========================
    // 🟪 REVIEWS PAGE
    // =========================
    @GetMapping("/marketing/reviews/product/{productId}")
    public String getReviewsByProduct(@PathVariable Long productId,
                                      Model model,
                                      HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !user.getRole().equals("Marketing Manager")) {
            return "redirect:/logincustomer";
        }

        model.addAttribute("reviews",
                marketingService.getProductReviews(productId));

        model.addAttribute("productId", productId);

        return "marketing-reviews-product";
    }

    @PostMapping("/marketing/reviews/delete/{id}")
    public String deleteReview(@PathVariable Long id) {

        Long productId = marketingService.deleteReview(id);

        return "redirect:/marketing/reviews/product/" + productId;
    }
    @GetMapping("/marketing/product/edit/{id}")
public String editProductPage(@PathVariable Long id, Model model) {

    Product product = marketingService.getProductById(id);

    model.addAttribute("product", product);

    return "marketing-edit-product";
}
@PostMapping("/marketing/product/update")
public String updateProduct(
        @RequestParam Long id,
        @RequestParam String name,
        @RequestParam BigDecimal price,
        @RequestParam("img") MultipartFile img,
        @RequestParam("imgcata") MultipartFile imgcata,
        @RequestParam("file3D") MultipartFile file3D,
        @RequestParam String description) throws IOException {

    marketingService.updateProduct(
            id, name, price, img, imgcata, file3D, description);

    return "redirect:/marketing/products/with-image";
}
}