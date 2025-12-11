import java.util.*;

public class CoinStorage {
    private final Map<Coin, Integer> coins = new EnumMap<>(Coin.class);

    public CoinStorage() {
        for (Coin c : Coin.values()) coins.put(c, 0);
    }

    public void addCoin(Coin coin) {
        coins.put(coin, coins.getOrDefault(coin, 0) + 1);
    }

    public void addCoins(Map<Coin, Integer> added) {
        for (Map.Entry<Coin, Integer> e : added.entrySet()) {
            coins.put(e.getKey(), coins.getOrDefault(e.getKey(), 0) + e.getValue());
        }
    }

    public boolean canGiveChange(double amount) {
        if (amount < 0.0001) return true;
        int remaining = (int) Math.round(amount * 100);
        List<Coin> sorted = new ArrayList<>(Arrays.asList(Coin.values()));
        sorted.sort((a, b) -> Integer.compare(b.getCents(), a.getCents()));

        Map<Coin, Integer> temp = new EnumMap<>(Coin.class);
        temp.putAll(coins);

        for (Coin coin : sorted) {
            int cval = coin.getCents();
            int use = Math.min(temp.getOrDefault(coin, 0), remaining / cval);
            remaining -= use * cval;
            if (remaining == 0) break;
        }
        return remaining == 0;
    }

    public Map<Coin, Integer> getChange(double amount) {
        Map<Coin, Integer> change = new EnumMap<>(Coin.class);
        for (Coin c : Coin.values()) change.put(c, 0);

        int remaining = (int) Math.round(amount * 100);
        List<Coin> sorted = new ArrayList<>(Arrays.asList(Coin.values()));
        sorted.sort((a, b) -> Integer.compare(b.getCents(), a.getCents()));

        for (Coin coin : sorted) {
            int cval = coin.getCents();
            int available = coins.getOrDefault(coin, 0);
            int take = Math.min(available, remaining / cval);
            if (take > 0) {
                change.put(coin, take);
                remaining -= take * cval;
            }
        }
        if (remaining != 0) {
            throw new RuntimeException("Cannot provide exact change for amount: " + amount);
        }
        change.entrySet().removeIf(e -> e.getValue() == 0);
        return change;
    }

    public void removeCoins(Map<Coin, Integer> change) {
        for (Map.Entry<Coin, Integer> e : change.entrySet()) {
            Coin coin = e.getKey();
            int count = e.getValue();
            int current = coins.getOrDefault(coin, 0);
            if (current < count) throw new RuntimeException("Attempt to remove more coins than available: " + coin);
            coins.put(coin, current - count);
        }
    }

    public double getTotal() {
        double sum = 0.0;
        for (Map.Entry<Coin, Integer> e : coins.entrySet()) {
            sum += e.getKey().getValue() * e.getValue();
        }
        return sum;
    }

    public Map<Coin, Integer> snapshot() {
        return new EnumMap<>(coins);
    }
}
