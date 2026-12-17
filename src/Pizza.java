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

    public List<Ingredient> getIngredients() {
        return ingredients;
    }


    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double getPrice() {
        return pricingStrategy.getPrice(ingredients, size);
    }
}
