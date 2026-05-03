package memoire.licence.Repository;

import memoire.licence.model.Order;
import memoire.licence.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
    
   
    List<Order> findByDeliveryIsNull();

    List<Order> findByDeliveryIsNotNullAndStatusNot(String status);

    List<Order> findByStatus(String status);

    List<Order> findByDeliveryId(Long deliveryId);
    List<Order> findByDeliveryIdAndStatusNot(Long deliveryId, String status);
}