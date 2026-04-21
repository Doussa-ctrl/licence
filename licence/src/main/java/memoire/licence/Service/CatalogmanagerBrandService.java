package memoire.licence.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.BrandRepository;
import memoire.licence.Repository.SexRepository;
import memoire.licence.model.Brand;
import memoire.licence.model.Sex;
@Service
public class CatalogmanagerBrandService {
     @Autowired
    private BrandRepository brandRepository;
    @Autowired
     private SexRepository sexRepository;
    // Get all brands except customers
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
              
    }

    // Add new brand
  public Brand addBrand(String name, String sexName) {

    Sex sex = sexRepository.findById(sexName).orElse(null);

    Brand brand = new Brand();
    brand.setName(name);
    brand.setSexName(sex);

    return brandRepository.save(brand);
}
    // Delete brand
    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }
    public List<Sex> getAllSex() {
    return sexRepository.findAll();
}
}

