package memoire.licence.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import memoire.licence.model.Product;
import memoire.licence.model.User;
import memoire.licence.model.WishlistItem;

public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {

   

    List<WishlistItem> findByUser(User user);

    boolean existsByUserAndProduct(User user, Product product);

  @Modifying
@Transactional
@Query("DELETE FROM WishlistItem w WHERE w.user.id = :userId AND w.product.id = :productId")
void deleteByUserAndProduct(@Param("userId") Long userId,
                            @Param("productId") Long productId);
}