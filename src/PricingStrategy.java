import java.util.List;

public interface PricingStrategy {
    double getPrice(List<Ingredient> ingredients, Size size);
}
