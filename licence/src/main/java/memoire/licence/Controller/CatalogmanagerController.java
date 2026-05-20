package memoire.licence.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import memoire.licence.Service.CatalogManagerService;
import memoire.licence.model.Product;

@Controller
public class CatalogmanagerController {

    @Autowired
    private CatalogManagerService catalogmanagerService;

   //brands

    @GetMapping("/catalogmanager/dashboard")
    public String brandsPage(Model model) {
        model.addAttribute("brands", catalogmanagerService.getAllBrands());
        model.addAttribute("sexList", catalogmanagerService.getAllSex());
        return "brands";
    }

    @PostMapping("/catalogmanager/dashboard")
    public String addBrand(@RequestParam String name,
                           @RequestParam String sexName) {

        catalogmanagerService.addBrand(name, sexName);
        return "redirect:/catalogmanager/dashboard";
    }

    @PostMapping("/catalogmanager/dashboard/{id}")
    public String deleteBrand(@PathVariable Long id) {

        catalogmanagerService.deleteBrand(id);
        return "redirect:/catalogmanager/dashboard";
    }

    // ================= PRODUCTS =================

    @GetMapping("/products")
    public String productpage(@RequestParam(required = false) Long brandId,
                              Model model) {

        List<Product> products;

        if (brandId == null) {
            products = catalogmanagerService.getAllProducts();
        } else {
            products = catalogmanagerService.getByBrand(brandId);
        }

        model.addAttribute("products", products);
        model.addAttribute("brandList", catalogmanagerService.getAllBrands());
        model.addAttribute("brandId", brandId);

        return "products";
    }

    @PostMapping("/products")
    public String add(@RequestParam String name,
                      @RequestParam BigDecimal price,
                      @RequestParam int stock,
                      @RequestParam Long brandId) {

        catalogmanagerService.addProduct(name, price, stock, brandId);
        return "redirect:/products";
    }

    @PostMapping("/products/{id}")
    public String delete(@PathVariable Long id) {

        catalogmanagerService.deleteProduct(id);
        return "redirect:/products";
    }
    @GetMapping("/products/edit/{id}")
public String showEditPage(@PathVariable Long id, Model model) {

    Product product = catalogmanagerService.getProductById(id);

    model.addAttribute("product", product);

    return "edit-product";
}
@PostMapping("/products/update/{id}")
public String updateProduct(@PathVariable Long id,
                            @RequestParam String name,
                            @RequestParam BigDecimal price,
                            @RequestParam int stock) {

   catalogmanagerService.updateProduct(id, name, price, stock);

    return "redirect:/products";
}
}