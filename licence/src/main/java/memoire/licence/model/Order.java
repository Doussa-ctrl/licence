package memoire.licence.model;



import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "orders")
public class Order {

   @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    private BigDecimal total;

    public BigDecimal getTotal() {
        return total;
    }
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    private String paymentMethod; // PAYPAL or CASH

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    private String status; // PENDING, PAID, DELIVERED
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    private LocalDateTime orderDate;

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
    public Order(){}
      private String fullName;
    public String getFullName() {
        return fullName;
    }
      public void setFullName(String fullName) {
          this.fullName = fullName;
      }
    private String phone;
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    private String address;

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
private List<OrderItem> items;

    public List<OrderItem> getItems() {
        return items;
    }
    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

  @ManyToOne
  @JoinColumn(name = "delivery_id")
    private User delivery;
  public User getDelivery() {
    return delivery;
  }
  public void setDelivery(User delivery) {
    this.delivery = delivery;
  }
}