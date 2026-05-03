package memoire.licence.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import memoire.licence.Repository.ProductRepository;
import memoire.licence.Repository.ReviewRepository;
import memoire.licence.model.Product;
import memoire.licence.model.Review;
import memoire.licence.model.User;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    
    public void addReview(Long productId, String comment, int rating, User user) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Review review = new Review();
        review.setComment(comment);
        review.setRating(rating);
        review.setUser(user);
        review.setProduct(product);

        reviewRepository.save(review);
    }

    // ✅ جلب Reviews
    public List<Review> getProductReviews(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

   
   
}