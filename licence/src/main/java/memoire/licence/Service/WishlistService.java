package memoire.licence.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import memoire.licence.Repository.ProductRepository;
import memoire.licence.Repository.WishlistRepository;
import memoire.licence.model.Product;
import memoire.licence.model.User;
import memoire.licence.model.WishlistItem;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ProductRepository productRepository;

    public void addToWishlist(User user, Long productId) {

        Product product = productRepository.findById(productId).orElse(null);

        if (product != null &&
            !wishlistRepository.existsByUserAndProduct(user, product)) {

            wishlistRepository.save(new WishlistItem(user, product));
        }
    }

 public List<WishlistItem> getWishlist(User user) {
        return wishlistRepository.findByUser(user);
    }

   public void remove(User user, Long productId) {
    wishlistRepository.deleteByUserAndProduct(user.getId(), productId);
}
}

