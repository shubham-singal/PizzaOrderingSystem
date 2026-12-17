import java.util.List;

public class PizzaOrderingSystem {


    public Order orderPizza(List<Pizza> pizzas, DeliveryMode deliveryMode) {
        if(pizzas == null || pizzas.isEmpty()) {
            throw new RuntimeException("Please provide a valid Pizza Order");
        }

        return new Order(pizzas, deliveryMode);
    }

    public Pizza createPizza(List<Ingredient> ingredients, Size size) {
        return new Pizza(ingredients, size);
    }

    public Pizza addTopping(Pizza pizza, Ingredient ingredient) {
        pizza.getIngredients().add(ingredient);
        return pizza;
    }

}
