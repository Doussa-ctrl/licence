
package memoire.licence.Service;

import memoire.licence.model.Product;
import memoire.licence.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarketingService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getProductsWithoutImage() {
        return productRepository.findByImgIsNull();
    }

    public List<Product> getProductsWithImage() {
        return productRepository.findByImgIsNotNull();
    }

    public void updateProductMedia(long id, String img, String detailsImg, String model3D) {
        Product product = productRepository.findById(id).orElseThrow();

        product.setImg(img);
        product.setImgcata(detailsImg);
        product.setFile3D(model3D);

        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}