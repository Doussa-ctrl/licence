package memoire.licence.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import memoire.licence.Service.CatalogService;
import memoire.licence.model.Brand;
import memoire.licence.model.Product;

@Controller
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    // ================= CATALOG PAGE =================

    @GetMapping("/catalog")
    public String showCatalog(
            @RequestParam(required = false) String sex,
            @RequestParam(required = false) Long brandId,
            Model model) {
        List<Brand> brands;
        if (sex != null && !sex.isEmpty()) {
            brands = catalogService.getBrandsBySex(sex);
        } else {
            brands = catalogService.getAllBrands();
        }
       List<Product> products;
products = catalogService.filterProducts(sex, brandId);
        model.addAttribute("brands", brands);
        model.addAttribute("products", products);
        model.addAttribute("selectedSex", sex);
        model.addAttribute("selectedBrand", brandId);
        return "catalog";
    }

    // ================= PRODUCT DETAILS =================

  @GetMapping("/product/{id}")
public String productDetails(
        @PathVariable Long id,
        @RequestParam(required = false) String sex,
        @RequestParam(required = false) Long brandId,
        Model model) {
    Product product = catalogService.getProductById(id);
    model.addAttribute("product", product);
    model.addAttribute("selectedSex", sex);
    model.addAttribute("selectedBrand", brandId);
    return "product-details";
}

}