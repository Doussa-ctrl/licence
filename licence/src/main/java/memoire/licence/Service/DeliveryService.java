
package memoire.licence.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import memoire.licence.Repository.OrderRepository;
import memoire.licence.Repository.UserRepository;
import memoire.licence.model.Order;
import memoire.licence.model.User;

@Service
public class DeliveryService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    // 🔁 update availability
    public void updateAvailability(Long userId, boolean available) {

        User user = userRepository.findById(userId)
                .orElseThrow();

        if (!"Delivery".equals(user.getRole())) {
            throw new RuntimeException("Not delivery user");
        }

        user.setAvailable(available);
        userRepository.save(user);
    }

    // 📦 my orders
public List<Order> getMyOrders(Long deliveryId) {
    return orderRepository.findByDeliveryIdAndStatusNot(deliveryId, "DELIVERED");
}

    // 🚚 deliver order
    public void deliverOrder(Long orderId, Long deliveryId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        if (order.getDelivery() == null ||
            !order.getDelivery().getId().equals(deliveryId)) {
            throw new RuntimeException("Not allowed");
        }

        if ("DELIVERED".equals(order.getStatus())) {
            return;
        }

        order.setStatus("DELIVERED");

        User delivery = order.getDelivery();
       

        orderRepository.save(order);
        userRepository.save(delivery);
    }
      // 🚚 IN TRANSIT
    public void startTransit(Long orderId, Long deliveryId) {

        Order order = orderRepository.findById(orderId).orElseThrow();

        if (order.getDelivery() == null ||
            !order.getDelivery().getId().equals(deliveryId)) {
            throw new RuntimeException("Not allowed");
        }

        if ("DELIVERED".equals(order.getStatus())) return;

        order.setStatus("IN_TRANSIT");
        orderRepository.save(order);
    }
    public Order getOrderWithItems(Long orderId, Long deliveryId) {

    Order order = orderRepository.findById(orderId)
            .orElseThrow();

    if (order.getDelivery() == null ||
        !order.getDelivery().getId().equals(deliveryId)) {
        throw new RuntimeException("Not allowed");
    }

    // Hibernate سيجلب items تلقائياً (إذا العلاقة جاهزة)
    return order;
}}