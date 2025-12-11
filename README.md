# Coffee Machine (Java OOP)

Simple Java console application that simulates a coffee machine. Implements clean OOP design with separate model classes, coin storage and a console UI.

## Project structure

```
src/
 ├── App.java
 ├── model/
 │    ├── Drink.java
 │    ├── IngredientStorage.java
 │    ├── Coin.java
 │    ├── CoinStorage.java
 │    └── CoffeeMachine.java
 └── util/
      ├── InsufficientChangeException.java
      ├── InsufficientIngredientsException.java
      ├── DrinkNotFoundException.java
      └── PaymentException.java
```

## Requirements

- Java 11+ (JDK must be installed and `javac` in PATH)

## Compile & Run (Windows PowerShell)

Run from the repository root (where `src` is located):

```powershell
mkdir -Force out
javac -d out "src\\model\\*.java" "src\\util\\*.java" src\\App.java
java -cp out App
```

If `javac` is not found, install a JDK and ensure the `bin` directory is on your `PATH`.

## Usage

- `1` Show drinks
- `2` Insert coin
- `3` Choose drink (enter drink name e.g. `Espresso`)
- `4` Cancel transaction (returns inserted coins)
- `5` Show ingredient levels
- `6` Refill ingredients (admin) — password: `admin`
- `7` Show machine coin total
- `0` Exit

## Notes

- Greedy algorithm used for making change in `CoinStorage`.
- Inserted coins are only added to the machine when a purchase is processed.
- Exceptions for payment/ingredients are in `src/util`.
