import java.math.BigDecimal;
import java.util.List;

public interface PricingStrategy {
    BigDecimal getPrice(List<Ingredient> ingredients, Size size);
}
