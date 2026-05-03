package memoire.licence.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.CartItemRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.model.CartItem;
import memoire.licence.model.Product;
import memoire.licence.model.User;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;

         //Add to cart
   public void addToCart(User user, Long productId) {

    Product product = productRepo.findById(productId).orElseThrow();

    Optional<CartItem> existing =
            cartRepo.findByUserAndProduct(user, product);

    if (existing.isPresent()) {
        CartItem item = existing.get();
        item.setQuantity(item.getQuantity() + 1);
        cartRepo.save(item);
    } else {
        CartItem item = new CartItem();
        item.setUser(user);
        item.setProduct(product);
        item.setQuantity(1);
        cartRepo.save(item);
    }
}
    //  عرض الكارت
    public List<CartItem> getCart(User user) {
        return cartRepo.findByUser(user);
    }

    //  حذف
    public void removeItem(Long id) {
        cartRepo.deleteById(id);
    }

    //  زيادة
 public void increase(Long id) {

    CartItem item = cartRepo.findById(id).orElseThrow();

    item.setQuantity(item.getQuantity() + 1);

    cartRepo.save(item);
}
    //  نقصان
    public void decrease(Long id) {
        CartItem item = cartRepo.findById(id).orElseThrow();

        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
            cartRepo.save(item);
        } else {
            cartRepo.delete(item);
        }
    }

    // 💰 Total (BigDecimal)
    public BigDecimal getCartTotal(User user) {

        List<CartItem> items = cartRepo.findByUser(user);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items) {
            BigDecimal itemTotal = item.getProduct()
                    .getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            total = total.add(itemTotal);
        }

        return total;
    }
    public void clearCart(User user) {
    List<CartItem> items = cartRepo.findByUser(user);
    cartRepo.deleteAll(items);
}
}