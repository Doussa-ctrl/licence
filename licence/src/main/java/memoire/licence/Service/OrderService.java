package memoire.licence.Service;

import memoire.licence.Repository.CartItemRepository;
import memoire.licence.Repository.OrderRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.model.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private CartItemRepository cartRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private ProductRepository productRepo;

@Transactional
public String placeOrder(User user,
                         String fullName,
                         String phone,
                         String address,
                         String paymentMethod) {

    List<CartItem> cart = cartRepo.findByUser(user);

    if (cart == null || cart.isEmpty()) {
        throw new RuntimeException("Cart is empty");
    }

    cart.sort(Comparator.comparing(c -> c.getProduct().getId()));

    Order order = new Order();
    order.setUser(user);
    order.setFullName(fullName);
    order.setPhone(phone);
    order.setAddress(address);
    order.setPaymentMethod(paymentMethod);
    order.setStatus("PENDING");
    order.setOrderDate(LocalDateTime.now());

    BigDecimal total = BigDecimal.ZERO;
    List<OrderItem> items = new ArrayList<>();

    for (CartItem c : cart) {

        Product p = productRepo.findWithLockById(c.getProduct().getId())
                .orElseThrow();

        if (c.getQuantity() > p.getStock()) {
            throw new RuntimeException("Not enough stock for " + p.getName());
        }

        p.setStock(p.getStock() - c.getQuantity());

        OrderItem item = new OrderItem();
        item.setProduct(p);
        item.setQuantity(c.getQuantity());
        item.setPrice(p.getPrice());
        item.setOrder(order);

        items.add(item);

        total = total.add(
            p.getPrice().multiply(BigDecimal.valueOf(c.getQuantity()))
        );
    }

    order.setItems(items);
    order.setTotal(total);

    orderRepo.save(order);
    cartRepo.deleteAll(cart);

    return "SUCCESS";
}

public List<Order> getOrdersByUser(User user) {
    return orderRepo.findByUser(user);
}
public Order getOrderById(Long id) {
    return orderRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));
}
}