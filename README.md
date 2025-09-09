# Gilded Rose Kata - Modern Java Refactoring

This project is a refactored version of the classic Gilded Rose kata, using the latest features of Java (Java 17+). The refactoring introduces a type-safe, maintainable, and testable design.

## Key Refactoring Points

- **Sealed interfaces and final classes**: The item update logic is split into a sealed interface (`ItemType`) and a set of final classes, one per item type (see `StandardItem`, `AgedBrie`, `Sulfuras`, `BackstagePass`, `ConjuredItem`).
- **Pattern matching and modern switch**: The item type is determined using a modern switch expression with pattern matching.
- **Encapsulation**: The original `Item` class is left unchanged, but all business logic uses its public getters and setters.
- **Separation of concerns**: Each item type encapsulates its own update rules, making the code easier to extend and maintain.
- **Support for Conjured items**: Conjured items degrade in quality twice as fast as standard items.
- **Immutable design where possible**: The new architecture favors immutability and clear responsibilities.

## Unit Testing & Coverage

- Comprehensive unit tests are provided in [`GildedRoseTest.java`](src/test/java/com/gildedrose/GildedRoseTest.java), covering all item types and business rules (standard, Aged Brie, Sulfuras, Backstage passes, Conjured, and edge cases).
- The test suite ensures a code coverage well above 80%.
- To run the tests:

```sh
./mvnw clean test
```

## Running the Application

You can run the TextTest fixture to see the system in action:

```sh
./mvnw exec:java
```
