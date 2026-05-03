package memoire.licence.Controller;

import memoire.licence.Service.MarketingService1;

import memoire.licence.model.User;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;

@Controller
public class MarketingController {

    @Autowired
    private MarketingService1 marketingService;

    // الصفحة 1
    @GetMapping("/marketingmanager/dashboard")
    public String showProductsWithoutImage(Model model) {
        model.addAttribute("products", marketingService.getProductsWithoutImage());
        return "marketing-products";
    }

    @PostMapping("/marketingmanager/dashboard/add-media")
    public String addMedia(
            @RequestParam long id,
            @RequestParam("img") MultipartFile img,
            @RequestParam("imgcata") MultipartFile imgcata,
            @RequestParam("file3D") MultipartFile file3D,
            @RequestParam("description") String description) throws IOException {

        String uploadDir = System.getProperty("user.dir") + "/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists())
            dir.mkdirs();

        String imgName = System.currentTimeMillis() + "_" + img.getOriginalFilename();
        String imgcataName = System.currentTimeMillis() + "_" + imgcata.getOriginalFilename();
        String file3DName = System.currentTimeMillis() + "_" + file3D.getOriginalFilename();

        img.transferTo(new File(uploadDir + imgName));
        imgcata.transferTo(new File(uploadDir + imgcataName));
        file3D.transferTo(new File(uploadDir + file3DName));

        marketingService.updateProductMedia(
                id,
                "/uploads/" + imgName,
                "/uploads/" + imgcataName,
                "/uploads/" + file3DName);

        marketingService.updateDescription(id, description);

        return "redirect:/marketingmanager/dashboard";
    }

    // الصفحة 2
    @GetMapping("/marketing/products/with-image")
    public String showProductsWithImage(Model model) {
        model.addAttribute("products", marketingService.getProductsWithImage());
        return "marketing-products1";
    }

    // حذف

    @PostMapping("/marketing/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        marketingService.deleteProduct(id);
        return "redirect:/marketing/products/with-image";
    }

    @PostMapping("/marketing/reviews/delete/{id}")
public String deleteReview(@PathVariable Long id) {

    Long productId = marketingService.deleteReview(id);

    return "redirect:/marketing/reviews/product/" + productId;
}
  
    @GetMapping("/marketing/reviews/product/{productId}")
    public String getReviewsByProduct(@PathVariable Long productId,
            Model model,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null || !user.getRole().equals("Marketing Manager")) {
            return "redirect:/logincustomer";
        }

        model.addAttribute("reviews", marketingService.getProductReviews(productId));
        model.addAttribute("productId", productId);

        return "marketing-reviews-product";
    }
}