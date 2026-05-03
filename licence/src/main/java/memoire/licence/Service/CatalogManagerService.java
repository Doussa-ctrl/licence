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

    // 🟩 BRANDS

    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    public Brand addBrand(String name, String sexName) {

        Sex sex = sexRepository.findById(sexName).orElse(null);

        Brand brand = new Brand();
        brand.setName(name);
        brand.setSexName(sex);

        return brandRepository.save(brand);
    }

    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }

    public List<Sex> getAllSex() {
        return sexRepository.findAll();
    }

    // 🟦 PRODUCTS

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void addProduct(String name, BigDecimal price, int stock, Long brandId) {

        Brand brand = brandRepository.findById(brandId).orElse(null);

        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        p.setBrand(brand);

        productRepository.save(p);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> getByBrand(Long brandId) {
        return productRepository.findByBrand_Id(brandId);
    }
}