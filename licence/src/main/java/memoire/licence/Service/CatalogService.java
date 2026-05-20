package memoire.licence.Service;

import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.BrandRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.model.Brand;
import memoire.licence.model.Product;

@Service
public class CatalogService {

    private final BrandRepository brandRepo;
    private final ProductRepository productRepo;

    public CatalogService(BrandRepository brandRepo, ProductRepository productRepo) {
        this.brandRepo = brandRepo;
        this.productRepo = productRepo;
    }

    // ================= BRANDS =================
    public List<Brand> getAllBrands() {
        return brandRepo.findByActiveTrue();
    }
    public List<Brand> getBrandsBySex(String sex) {
        return brandRepo.findBySexNameNameAndActiveTrue(sex);
    }
    // ================= PRODUCTS FILTER =================
    public List<Product> filterProducts(String sex, Long brandId) {
        if (sex != null && !sex.isEmpty() && brandId != null) {
            return productRepo
                .findByBrand_SexName_NameAndBrand_IdAndActiveTrueAndImgIsNotNull(sex, brandId);
        }else
       
            return Collections.emptyList();
       
      
    }

    // ================= PRODUCT BY ID =================

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }
}