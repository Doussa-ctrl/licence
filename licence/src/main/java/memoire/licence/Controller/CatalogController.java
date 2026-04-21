package memoire.licence.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import memoire.licence.model.Brand;
import memoire.licence.model.Product;
import memoire.licence.Service.CatalogService;

@Controller
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    // صفحة الكاتالوج
    @GetMapping("/catalog")
    public String showCatalog(
            @RequestParam(required = false) String sex,
            @RequestParam(required = false) Long brandId,
            Model model) {

        List<Brand> brands = null;
        List<Product> products = null;

        // إذا اختار sex
        if (sex != null) {
            brands = catalogService.getBrandsBySex(sex);
        }

        // إذا اختار brand
        if (brandId != null) {
            products = catalogService.getProductsByBrand(brandId);
        }

        model.addAttribute("brands", brands);
        model.addAttribute("products", products);
        model.addAttribute("selectedSex", sex);
        model.addAttribute("selectedBrand", brandId);

        return "catalog";
    }
    @GetMapping("/product/{id}")
public String productDetails(@PathVariable Long id, Model model) {

    Product product = catalogService.getProductById(id);

    model.addAttribute("product", product);

    return "product-details";
}

}