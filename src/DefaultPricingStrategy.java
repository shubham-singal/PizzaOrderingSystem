import java.util.List;

public class DefaultPricingStrategy implements PricingStrategy {
    @Override
    public double getPrice(List<Ingredient> ingredients, Size size) {
        return 0;
    }
}
