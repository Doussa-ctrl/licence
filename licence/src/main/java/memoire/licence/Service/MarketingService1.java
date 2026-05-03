package memoire.licence.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.ProductRepository;
import memoire.licence.Repository.ReviewRepository;
import memoire.licence.model.Product;
import memoire.licence.model.Review;

@Service
public class MarketingService1 {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    // 🟩 PRODUCTS WITHOUT IMAGE
    public List<Product> getProductsWithoutImage() {
        return productRepository.findByImgIsNull();
    }

    // 🟦 PRODUCTS WITH IMAGE
    public List<Product> getProductsWithImage() {
        return productRepository.findByImgIsNotNull();
    }

    // 🟨 UPDATE MEDIA (img + imgcata + 3D)
    public void updateProductMedia(long id, String img, String detailsImg, String model3D) {

        Product product = productRepository.findById(id).orElseThrow();

        product.setImg(img);
        product.setImgcata(detailsImg);
        product.setFile3D(model3D);

        productRepository.save(product);
    }

    // 🟧 UPDATE DESCRIPTION
    public void updateDescription(long id, String description) {

        Product product = productRepository.findById(id).orElseThrow();

        product.setDescription(description);

        productRepository.save(product);
    }

    // 🟥 DELETE PRODUCT
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // 🟪 REVIEWS

    public List<Review> getProductReviews(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Long deleteReview(Long reviewId) {

    Review review = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new RuntimeException("Review not found"));

    Long productId = review.getProduct().getId();

    reviewRepository.delete(review);

    return productId;
}

   
}