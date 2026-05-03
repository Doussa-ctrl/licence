package memoire.licence.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import memoire.licence.model.Brand;
import memoire.licence.model.Product;
import memoire.licence.Repository.BrandRepository;
import memoire.licence.Repository.ProductRepository;

@Service
public class CatalogService {
    private final BrandRepository brandRepo;
    private final ProductRepository productRepo;

    public CatalogService(BrandRepository brandRepo, ProductRepository productRepo) {
        this.brandRepo = brandRepo;
        this.productRepo = productRepo;
    }

    public List<Brand> getBrandsBySex(String sexName) {
        return brandRepo.findBySexNameName(sexName);
    }

  public List<Product> getProductsByBrand(Long brandId) {
    return productRepo.findByBrand_IdAndImgIsNotNull(brandId);
}

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }
}