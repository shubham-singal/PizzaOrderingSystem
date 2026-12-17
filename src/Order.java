import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String orderId;
    private final List<Pizza> pizzas;
    private final BigDecimal price;
    private final DeliveryMode deliveryMode;


    public Order(List<Pizza> pizzas, DeliveryMode deliveryMode) {
        orderId = String.valueOf(UUID.randomUUID());
        this.pizzas = new ArrayList<>(pizzas);
        this.deliveryMode = deliveryMode;
        price = calculatePrice();

    }

    public String getOrderId() {
        return orderId;
    }

    public List<Pizza> getPizzas() {
        return new ArrayList<>(pizzas);
    }

    public DeliveryMode getDeliveryMode() {
        return deliveryMode;
    }

    public BigDecimal getPrice() {
        return price;
    }

    private BigDecimal calculatePrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Pizza pizza : pizzas) {
            totalPrice = totalPrice.add(pizza.getPrice());
        }

        return totalPrice;
    }
}
