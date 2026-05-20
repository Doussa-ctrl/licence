package memoire.licence.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.BrandRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.Repository.SexRepository;
import memoire.licence.model.Brand;
import memoire.licence.model.Product;
import memoire.licence.model.Sex;

@Service
public class CatalogManagerService {

    @Autowired
    private BrandRepository brandRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SexRepository sexRepository;

    // =========================
    // 🟣 BRANDS
    // =========================

    public List<Brand> getAllBrands() {
        return brandRepository.findByActiveTrue();
    }

    public List<Brand> getBrandsBySex(String sexName) {
        return brandRepository.findBySexNameNameAndActiveTrue(sexName);
    }

    public List<Sex> getAllSex() {
        return sexRepository.findAll();
    }

    public Brand addBrand(String name, String sexName) {

        Sex sex = sexRepository.findById(sexName)
                .orElseThrow(() -> new RuntimeException("Sex not found"));

        Brand brand = new Brand();
        brand.setName(name);
        brand.setSexName(sex);
        brand.setActive(true);

        return brandRepository.save(brand);
    }

    // ❌ Soft Delete Brand
    public void deleteBrand(Long id) {

        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        brand.setActive(false);

        // تعطيل منتجاته
        for (Product p : brand.getProducts()) {
            p.setActive(false);
            productRepository.save(p);
        }

        brandRepository.save(brand);
    }

    // =========================
    // 🟢 PRODUCTS
    // =========================

    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrueAndBrand_ActiveTrue();
    }

    public List<Product> getByBrand(Long brandId) {
        return productRepository.findByBrand_IdAndActiveTrueAndBrand_ActiveTrue(brandId);
    }

    public void addProduct(String name, BigDecimal price, int stock, Long brandId) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        if (!brand.isActive()) {
            throw new RuntimeException("Cannot add product to inactive brand");
        }

        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        p.setBrand(brand);
        p.setActive(true);

        productRepository.save(p);
    }

    // ❌ Soft Delete Product
    public void deleteProduct(Long id) {

        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        p.setActive(false);

        productRepository.save(p);
    }
    public void updateProduct(Long id,
                          String name,
                          BigDecimal price,
                          int stock) {

    Product product = productRepository.findById(id).orElse(null);

    if(product != null) {

        product.setName(name);
        product.setPrice(price);
        product.setStock(stock);

        productRepository.save(product);
    }
}
public Product getProductById(Long id) {

    return productRepository.findById(id).orElse(null);

}
}