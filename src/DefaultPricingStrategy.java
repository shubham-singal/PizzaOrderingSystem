import java.math.BigDecimal;
import java.util.List;

public class DefaultPricingStrategy implements PricingStrategy {
    @Override
    public BigDecimal getPrice(List<Ingredient> ingredients, Size size) {
        return new BigDecimal(0);
    }
}
