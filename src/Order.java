import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String orderId;
    private final List<Pizza> pizzas;
    private final double price;
    private final DeliveryMode deliveryMode;


    public Order(List<Pizza> pizzas, DeliveryMode deliveryMode) {
        orderId = String.valueOf(UUID.randomUUID());
        this.pizzas = pizzas;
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

    public double getPrice() {
        return price;
    }

    private double calculatePrice() {
        double totalPrice = 0;
        for(Pizza pizza : pizzas) {
            totalPrice += pizza.getPrice();
        }
        return totalPrice;
    }
}
