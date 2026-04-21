package memoire.licence.Controller;

import memoire.licence.Service.MarketingService;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class MarketingController {

    @Autowired
    private MarketingService marketingService;

    // الصفحة 1
    @GetMapping("/marketingmanager/dashboard")
    public String showProductsWithoutImage(Model model) {
        model.addAttribute("products", marketingService.getProductsWithoutImage());
        return "marketing-products";
    }

    // Upload
    @PostMapping("/marketingmanager/dashboard/add-media")
    public String addMedia(
            @RequestParam long id,
            @RequestParam("img") MultipartFile img,
            @RequestParam("imgcata") MultipartFile imgcata,
            @RequestParam("file3D") MultipartFile file3D) {

        try {
            String uploadDir = System.getProperty("user.dir") + "/uploads/";

            // إنشاء المجلد إذا غير موجود
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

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
                    "/uploads/" + file3DName
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/marketingmanager/dashboard";
    }

    // الصفحة 2
    @GetMapping("/marketing/products/with-image")
    public String showProductsWithImage(Model model) {
        model.addAttribute("products", marketingService.getProductsWithImage());
        return "marketing-products1";
    }

    // حذف
    @GetMapping("/marketing/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        marketingService.deleteProduct(id);
        return "redirect:/marketing/products/with-image";
    }
}