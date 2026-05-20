package memoire.licence.Service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import memoire.licence.Repository.BrandRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.Repository.ReviewRepository;
import memoire.licence.Repository.SexRepository;
import memoire.licence.model.Brand;
import memoire.licence.model.Product;
import memoire.licence.model.Review;
import memoire.licence.model.Sex;

@Service
public class MarketingService1 {
@Autowired
 private BrandRepository brandRepository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ReviewRepository reviewRepository;
  @Autowired
    private SexRepository sexRepository;

    // =========================
    // 🟢 TO COMPLETE PRODUCTS
    // =========================
    public List<Product> getProductsWithoutImage() {
        return productRepository
                .findByActiveTrueAndBrand_ActiveTrueAndImgIsNull();
    }

    // =========================
    // 🟣 COMPLETED PRODUCTS
    // =========================
   public List<Product> getProductsWithImageFiltered(String sex, Long brandId) {
    if (brandId != null) {
        return productRepository
                .findByBrand_IdAndActiveTrueAndBrand_ActiveTrueAndImgIsNotNull(brandId);
    }
    if (sex != null && !sex.isEmpty()) {
        return productRepository
                .findByBrand_SexName_NameAndActiveTrueAndBrand_ActiveTrueAndImgIsNotNull(sex);
    }
    return productRepository
            .findByActiveTrueAndBrand_ActiveTrueAndImgIsNotNull();
}

   public void addMedia(long id,
                     MultipartFile img,
                     MultipartFile imgcata,
                     MultipartFile file3D,
                     String description) throws IOException {
    Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
    String uploadDir = System.getProperty("user.dir") + "/uploads/";
    File dir = new File(uploadDir);
    if (!dir.exists()) dir.mkdirs();
    // ===== IMAGE 1 =====
    if (img != null && !img.isEmpty()) {
        String imgName = System.currentTimeMillis() + "_" + img.getOriginalFilename();
        img.transferTo(new File(uploadDir + imgName));
        product.setImg("/uploads/" + imgName);
    }
    // ===== IMAGE 2 =====
    if (imgcata != null && !imgcata.isEmpty()) {
        String imgcataName = System.currentTimeMillis() + "_" + imgcata.getOriginalFilename();
        imgcata.transferTo(new File(uploadDir + imgcataName));
        product.setImgcata("/uploads/" + imgcataName);
    }
    // ===== 3D FILE (IMPORTANT FIX) =====
    if (file3D != null && !file3D.isEmpty()
            && file3D.getOriginalFilename() != null
            && !file3D.getOriginalFilename().isBlank()) {

        String file3DName = System.currentTimeMillis() + "_" + file3D.getOriginalFilename();
        file3D.transferTo(new File(uploadDir + file3DName));

        product.setFile3D("/uploads/" + file3DName);
    }
    product.setDescription(description);
    productRepository.save(product);
}
   

    // =========================
    // 🟠 ADD DESCRIPTION
    // =========================
    public void updateDescription(long id, String description) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setDescription(description);

        productRepository.save(product);
    }

    // =========================
    // 🟪 REVIEWS
    // =========================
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
    public List<Brand> getBrandsBySex(String sexName) {

    if (sexName == null || sexName.isEmpty()) {
        return brandRepository.findByActiveTrue();
    }

    return brandRepository.findBySexNameNameAndActiveTrue(sexName);
}
public List<Sex> getAllSex() {
    return sexRepository.findAll();
}
public void updateProduct(
        Long id,
        String name,
        BigDecimal price,
        MultipartFile img,
        MultipartFile imgcata,
        MultipartFile file3D,
        String description) throws IOException {

    Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));

    product.setName(name);
    product.setPrice(price);

    String uploadDir = System.getProperty("user.dir") + "/uploads/";
    File dir = new File(uploadDir);
    if (!dir.exists()) dir.mkdirs();

    if (!img.isEmpty()) {
        String imgName = System.currentTimeMillis() + "_" + img.getOriginalFilename();
        img.transferTo(new File(uploadDir + imgName));
        product.setImg("/uploads/" + imgName);
    }

    if (!imgcata.isEmpty()) {
        String imgcataName = System.currentTimeMillis() + "_" + imgcata.getOriginalFilename();
        imgcata.transferTo(new File(uploadDir + imgcataName));
        product.setImgcata("/uploads/" + imgcataName);
    }

    if (!file3D.isEmpty()) {
        String file3DName = System.currentTimeMillis() + "_" + file3D.getOriginalFilename();
        file3D.transferTo(new File(uploadDir + file3DName));
        product.setFile3D("/uploads/" + file3DName);
    }

    product.setDescription(description);

    productRepository.save(product);
}
public Product getProductById(Long id) {

    return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
}
}