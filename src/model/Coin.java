public enum Coin {
    FIVE_CENTS(0.05),
    TEN_CENTS(0.10),
    TWENTY_CENTS(0.20),
    FIFTY_CENTS(0.50),
    ONE_EURO(1.00),
    TWO_EURO(2.00);

    private final double value;

    Coin(double value) { this.value = value; }

    public double getValue() { return value; }
    public int getCents() { return (int) Math.round(value * 100); }
}
