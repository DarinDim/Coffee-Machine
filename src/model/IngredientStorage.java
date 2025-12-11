public class IngredientStorage {
    private int water;
    private int coffee;
    private int tea;
    private int sugar;
    private int cream;

    public IngredientStorage(int water, int coffee, int tea, int sugar, int cream) {
        this.water = water;
        this.coffee = coffee;
        this.tea = tea;
        this.sugar = sugar;
        this.cream = cream;
    }

    public boolean hasEnough(Drink drink) {
        if (drink == null) return false;
        return water >= drink.getWaterNeeded()
                && coffee >= drink.getCoffeeNeeded()
                && tea >= drink.getTeaNeeded()
                && sugar >= drink.getSugarNeeded()
                && cream >= drink.getCreamNeeded();
    }

    public void useIngredients(Drink drink) {
        if (!hasEnough(drink)) {
            throw new RuntimeException("Not enough ingredients for " + (drink == null ? "null" : drink.getName()));
        }
        water -= drink.getWaterNeeded();
        coffee -= drink.getCoffeeNeeded();
        tea -= drink.getTeaNeeded();
        sugar -= drink.getSugarNeeded();
        cream -= drink.getCreamNeeded();
    }

    public void refillAll() {
        water = 1000;
        coffee = 500;
        tea = 500;
        sugar = 300;
        cream = 300;
    }

    public String getStatus() {
        return String.format("Water: %dml, Coffee: %d, Tea: %d, Sugar: %d, Cream: %d", water, coffee, tea, sugar, cream);
    }

    public int getWater() { return water; }
    public int getCoffee() { return coffee; }
    public int getTea() { return tea; }
    public int getSugar() { return sugar; }
    public int getCream() { return cream; }
}
