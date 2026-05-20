package memoire.licence.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import memoire.licence.Repository.OrderItemRepository;
import memoire.licence.Repository.ProductRepository;
import memoire.licence.model.Product;

@Service
public class ChatService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // 💰 استخراج السعر
    private BigDecimal extractPrice(String message) {

        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\d+").matcher(message);

        if (matcher.find()) {
            return new BigDecimal(matcher.group());
        }

        return null;
    }

    // 👤 استخراج الجنس
    private String detectSex(String message) {

        message = message.toLowerCase();

        if (message.contains("رجالي") || message.contains("homme") || message.contains("men")) {
            return "Homme";
        }

        if (message.contains("نسائي") || message.contains("femme") || message.contains("women")) {
            return "Femme";
        }

      return null;
    }

    // 💰 البحث بالسعر فقط
    private List<Product> handlePrice(String message) {
        BigDecimal price = extractPrice(message);
        String sex = detectSex(message);
        if (price == null) {
            return List.of();
        }
        List<Product> products;
        if (message.contains("فوق") || message.contains("اكثر") || message.contains("more then")) {
            products = productRepository
                    .findByPriceGreaterThanEqualAndActiveTrue(price);
        } else {
           products = productRepository
        .findByPriceLessThanEqualAndActiveTrue(price);
        }
        // 👤 فلترة الجنس
        if (sex != null) {
            products = products.stream()
                    .filter(p -> p.getBrand() != null &&
                            p.getBrand().getSexName() != null &&
                            p.getBrand().getSexName().getName() != null &&
                            p.getBrand().getSexName().getName().equalsIgnoreCase(sex))
                    .toList();
        }
        return cleanProducts(products);
    }
    private List<Product> handleBestSellers(String message) {
    String sex = detectSex(message);
    List<Product> products = orderItemRepository.findBestSellingProducts();
    if (products == null || products.isEmpty()) {
        return List.of();
    }
    // ✅ active only
    products = products.stream()
            .filter(Product::isActive)
            .toList();
    // 👤 فلترة الجنس
    if (sex != null) {
        products = products.stream()
                .filter(p ->
                        p.getBrand() != null &&
                        p.getBrand().getSexName() != null &&
                        p.getBrand().getSexName().getName() != null &&
                        p.getBrand().getSexName().getName().equalsIgnoreCase(sex)
                )
                .toList();
    }
   products = products.stream()
        .limit(10)
        .toList();
return cleanProducts(products);
}

    public String processMessage(String message) {

        List<Product> products;

        message = message.toLowerCase();

        // 🔥 الأكثر مبيعًا
        if (message.contains("مبيعا") ||
                message.contains("best") ||
                message.contains("top")) {

            products = handleBestSellers(message);
        }

        // 💰 السعر
        else if (extractPrice(message) != null) {

            products = handlePrice(message);
        }

      
        else {
            return "not found";
        }

        return format(products);
    }
private List<Product> cleanProducts(List<Product> products) {

    if (products == null) {
        return List.of();
    }

    return products.stream()
            .filter(Product::isActive)
            .filter(p ->
                    p.getImg() != null &&
                    !p.getImg().isBlank()
            )
            .toList();
}
    // 🎨 format العرض
   private String format(List<Product> products) {
    if (products == null || products.isEmpty()) {
        return "No products found";
    }
    return products.stream()
            .map(p ->
                    "<div class='product-card'>" +
                    "<h3>" + p.getName() + "</h3>" +
                    "<p>" +
                    (p.getBrand() != null
                            ? p.getBrand().getName()
                            : "No Brand") +
                    "</p>" +
                    "<p>" + p.getPrice() + " DA</p>" +
                    "<a class='product-btn' href='/product/" +
                    p.getId() +
                    "'>" +
                    "View Product" +
                    "</a>" +
                    "</div>"
            )
            .collect(Collectors.joining());
}
}