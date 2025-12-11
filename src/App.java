import java.util.*;

public class App {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        IngredientStorage ingredients = new IngredientStorage(1000, 500, 500, 300, 300);
        CoinStorage coinStorage = new CoinStorage();
        Map<Coin, Integer> seed = new EnumMap<>(Coin.class);
        seed.put(Coin.FIVE_CENTS, 20);
        seed.put(Coin.TEN_CENTS, 20);
        seed.put(Coin.TWENTY_CENTS, 20);
        seed.put(Coin.FIFTY_CENTS, 10);
        seed.put(Coin.ONE_EURO, 10);
        seed.put(Coin.TWO_EURO, 5);
        coinStorage.addCoins(seed);

        CoffeeMachine machine = new CoffeeMachine(ingredients, coinStorage);

        machine.addDrink(new Drink("Espresso", 1.20, 50, 18, 0, 0, 0));
        machine.addDrink(new Drink("Americano", 1.50, 100, 15, 0, 0, 0));
        machine.addDrink(new Drink("Tea", 1.00, 150, 0, 5, 0, 0));
        machine.addDrink(new Drink("Cappuccino", 2.00, 80, 15, 0, 1, 30));

        boolean running = true;
        while (running) {
            System.out.println("\n=== Coffee Machine ===");
            System.out.println("Inserted: Euro " + String.format("%.2f", machine.getInsertedMoney()));
            System.out.println("1) Show drinks");
            System.out.println("2) Insert coin");
            System.out.println("3) Choose drink");
            System.out.println("4) Cancel transaction (return coins)");
            System.out.println("5) Show ingredient levels");
            System.out.println("6) Refill ingredients (admin)");
            System.out.println("7) Show machine coin total");
            System.out.println("0) Exit");
            System.out.print("Select: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": showDrinks(machine); break;
                    case "2": insertCoin(machine); break;
                    case "3": chooseDrink(machine); break;
                    case "4": cancel(machine); break;
                    case "5": System.out.println(machine.getIngredientStorage().getStatus()); break;
                    case "6": refill(machine); break;
                    case "7": System.out.println("Machine total: Euro " + String.format("%.2f", machine.getCoinStorage().getTotal())); break;
                    case "0": running = false; break;
                    default: System.out.println("Unknown option");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        System.out.println("Goodbye!");
    }

    private static void showDrinks(CoffeeMachine machine) {
        System.out.println("Available drinks:");
        for (Drink d : machine.listDrinks()) System.out.println(" - " + d.toString());
    }

    private static void insertCoin(CoffeeMachine machine) {
        System.out.println("Insert coin: ");
        Coin[] coins = Coin.values();
        for (int i = 0; i < coins.length; i++) System.out.printf("%d) %s - Euro %.2f\n", i + 1, coins[i].name(), coins[i].getValue());
        System.out.print("Select coin or 0 to cancel: ");
        String line = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(line);
            if (idx == 0) return;
            if (idx < 1 || idx > coins.length) { System.out.println("Invalid coin selection"); return; }
            Coin chosen = coins[idx - 1];
            machine.insertCoin(chosen);
            System.out.println("Inserted " + chosen.name() + " (Euro " + String.format("%.2f", chosen.getValue()) + ")");
        } catch (NumberFormatException e) { System.out.println("Invalid input"); }
    }

    private static void chooseDrink(CoffeeMachine machine) {
        System.out.print("Enter drink name: ");
        String name = scanner.nextLine().trim();
        try {
            Drink d = null;
            for (Drink dd : machine.listDrinks()) if (dd.getName().equalsIgnoreCase(name)) d = dd;
            if (d == null) { System.out.println("Drink not found"); return; }

            if (!machine.getIngredientStorage().hasEnough(d)) { System.out.println("Machine does not have enough ingredients for " + d.getName()); return; }
            if (machine.getInsertedMoney() + 1e-9 < d.getPrice()) { System.out.println("Insufficient money. Price: Euro " + String.format("%.2f", d.getPrice())); return; }

            Map<Coin, Integer> change = machine.processPayment(d);
            machine.getIngredientStorage().useIngredients(d);

            System.out.println("Preparing " + d.getName() + "... Done!");
            if (change != null && !change.isEmpty()) {
                System.out.println("Returned change:");
                for (Map.Entry<Coin, Integer> e : change.entrySet()) System.out.println(" - " + e.getKey().name() + " x " + e.getValue());
            }
        } catch (RuntimeException ex) { System.out.println("Could not prepare drink: " + ex.getMessage()); }
    }

    private static void cancel(CoffeeMachine machine) {
        List<Coin> returned = machine.cancelTransaction();
        if (returned.isEmpty()) { System.out.println("No coins to return"); return; }
        System.out.println("Returned coins:");
        Map<Coin, Integer> counts = new EnumMap<>(Coin.class);
        for (Coin c : returned) counts.put(c, counts.getOrDefault(c, 0) + 1);
        for (Map.Entry<Coin, Integer> e : counts.entrySet()) System.out.println(" - " + e.getKey().name() + " x " + e.getValue());
    }

    private static void refill(CoffeeMachine machine) {
        System.out.print("Admin password: ");
        String pw = scanner.nextLine().trim();
        if (!"admin".equals(pw)) { System.out.println("Wrong password"); return; }
        machine.getIngredientStorage().refillAll();
        System.out.println("Ingredients refilled.");
    }
}
