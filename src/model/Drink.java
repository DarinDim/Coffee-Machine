public class Drink {
    private final String name;
    private final double price;
    private final int waterNeeded;
    private final int coffeeNeeded;
    private final int teaNeeded;
    private final int sugarNeeded;
    private final int creamNeeded;

    public Drink(String name, double price, int waterNeeded, int coffeeNeeded, int teaNeeded, int sugarNeeded, int creamNeeded) {
        this.name = name;
        this.price = price;
        this.waterNeeded = waterNeeded;
        this.coffeeNeeded = coffeeNeeded;
        this.teaNeeded = teaNeeded;
        this.sugarNeeded = sugarNeeded;
        this.creamNeeded = creamNeeded;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getWaterNeeded() { return waterNeeded; }
    public int getCoffeeNeeded() { return coffeeNeeded; }
    public int getTeaNeeded() { return teaNeeded; }
    public int getSugarNeeded() { return sugarNeeded; }
    public int getCreamNeeded() { return creamNeeded; }

    @Override
    public String toString() {
        return String.format("%s - Euro %.2f (W:%d C:%d T:%d S:%d Cr:%d)", name, price, waterNeeded, coffeeNeeded, teaNeeded, sugarNeeded, creamNeeded);
    }
}
