import java.util.*;

public class CoffeeMachine {
    private final Map<String, Drink> menu = new LinkedHashMap<>();
    private final IngredientStorage ingredientStorage;
    private final CoinStorage coinStorage;
    private final List<Coin> insertedCoins = new ArrayList<>();
    private double insertedMoney = 0.0;

    public CoffeeMachine(IngredientStorage ingredientStorage, CoinStorage coinStorage) {
        this.ingredientStorage = ingredientStorage;
        this.coinStorage = coinStorage;
    }

    public void addDrink(Drink drink) { menu.put(drink.getName().toLowerCase(), drink); }

    public List<Drink> listDrinks() { return new ArrayList<>(menu.values()); }

    public void insertCoin(Coin coin) { insertedCoins.add(coin); insertedMoney += coin.getValue(); }

    public List<Coin> cancelTransaction() { List<Coin> returned = new ArrayList<>(insertedCoins); insertedCoins.clear(); insertedMoney = 0.0; return returned; }

    public boolean canBuy(Drink drink) {
        if (drink == null) return false;
        if (!ingredientStorage.hasEnough(drink)) return false;
        return insertedMoney + 1e-9 >= drink.getPrice();
    }

    public Map<Coin, Integer> processPayment(Drink drink) {
        if (drink == null) throw new PaymentException("Drink is null");
        if (insertedMoney + 1e-9 < drink.getPrice()) throw new PaymentException("Insufficient money inserted");

        double changeAmount = insertedMoney - drink.getPrice();

        Map<Coin, Integer> added = new EnumMap<>(Coin.class);
        for (Coin c : Coin.values()) added.put(c, 0);
        for (Coin c : insertedCoins) added.put(c, added.getOrDefault(c, 0) + 1);
        coinStorage.addCoins(added);

        if (!coinStorage.canGiveChange(changeAmount)) {
            Map<Coin, Integer> toRemove = new EnumMap<>(Coin.class);
            for (Coin c : Coin.values()) toRemove.put(c, added.getOrDefault(c, 0));
            coinStorage.removeCoins(toRemove);
            throw new InsufficientChangeException("Machine cannot provide change for: " + changeAmount);
        }

        Map<Coin, Integer> change = coinStorage.getChange(changeAmount);
        coinStorage.removeCoins(change);

        insertedCoins.clear();
        insertedMoney = 0.0;

        return change;
    }

    public boolean prepareDrink(String name) {
        if (name == null) throw new DrinkNotFoundException("No drink name provided");
        Drink drink = menu.get(name.toLowerCase());
        if (drink == null) throw new DrinkNotFoundException("Drink not found: " + name);
        if (!ingredientStorage.hasEnough(drink)) throw new InsufficientIngredientsException("Not enough ingredients for " + drink.getName());
        if (insertedMoney + 1e-9 < drink.getPrice()) throw new PaymentException("Insufficient money. Price: " + drink.getPrice() + " inserted: " + insertedMoney);

        ingredientStorage.useIngredients(drink);

        Map<Coin, Integer> change = processPayment(drink);

        return true;
    }

    public IngredientStorage getIngredientStorage() { return ingredientStorage; }
    public CoinStorage getCoinStorage() { return coinStorage; }
    public double getInsertedMoney() { return insertedMoney; }
    public List<Coin> getInsertedCoins() { return new ArrayList<>(insertedCoins); }
}
