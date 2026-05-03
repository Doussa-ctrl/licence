package memoire.licence.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import memoire.licence.model.CartItem;
import memoire.licence.model.Product;
import memoire.licence.model.User;


    @Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUser(User user);

   Optional<CartItem> findByUserAndProduct(User user, Product product);
}

