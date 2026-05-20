package memoire.licence.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.OrderRepository;
import memoire.licence.Repository.UserRepository;
import memoire.licence.model.Order;
import memoire.licence.model.User;

@Service
public class AdminOrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    // 🟡 Pending (not assigned)
    public List<Order> getPendingOrders() {
        return orderRepository.findByDeliveryIsNull();
    }

    // 🟠 Active (assigned not delivered)
    public List<Order> getActiveOrders() {
        return orderRepository.findByDeliveryIsNotNullAndStatusNot("DELIVERED");
    }

    // 🟢 Delivered
    public List<Order> getDeliveredOrders() {
        return orderRepository.findByStatus("DELIVERED");
    }
    // 🚚 available delivery
  public List<User> getAvailableDelivery() {
    return userRepository
            .findByRoleAndAvailableAndActive(
                    "Delivery",
                    true,
                    true
            );
}
    // 🔗 assign order
    public void assignOrder(Long orderId, Long deliveryId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow();
        User delivery = userRepository.findById(deliveryId)
                .orElseThrow();
        if (!delivery.isAvailable()) {
            throw new RuntimeException("Delivery not available");
        }
        order.setDelivery(delivery);
        order.setStatus("ASSIGNED");
        delivery.setAvailable(false);
        orderRepository.save(order);
        userRepository.save(delivery);
    }
    public void deleteOrder(Long id)
{
    orderRepository.deleteById(id);
}
}