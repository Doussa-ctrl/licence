package memoire.licence.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import memoire.licence.model.Order;
import memoire.licence.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrder(Order order);
}
