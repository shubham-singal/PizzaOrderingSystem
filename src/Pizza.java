import java.math.BigDecimal;
import java.util.List;

public class Pizza {
    private final List<Ingredient> ingredients;
    private final Size size;
    private PricingStrategy pricingStrategy;

    public Pizza(List<Ingredient> ingredients, Size size) {
        this.ingredients = ingredients;
        this.size = size;
        this.pricingStrategy = new DefaultPricingStrategy();
    }

    public Pizza(List<Ingredient> ingredients, Size size, PricingStrategy pricingStrategy) {
        this.ingredients = ingredients;
        this.size = size;
        this.pricingStrategy = pricingStrategy;
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }


    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public BigDecimal getPrice() {
        return pricingStrategy.getPrice(ingredients, size);
    }
}
