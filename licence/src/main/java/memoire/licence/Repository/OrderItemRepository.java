package memoire.licence.Repository;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import memoire.licence.model.Order;
import memoire.licence.model.OrderItem;
import memoire.licence.model.Product;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrder(Order order);
    @Query("""
        SELECT oi.product
        FROM OrderItem oi
        GROUP BY oi.product
        ORDER BY SUM(oi.quantity) DESC
    """)
    List<Product> findBestSellingProducts();

}
