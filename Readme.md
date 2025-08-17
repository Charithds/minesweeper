# Minesweeper Game

A console-based Minesweeper game built using Java.

## Requirements

- Java 21 or higher
- Maven 3.9+
- Tested on Linux Ubuntu 22.04
- Please note that the project uses Lombok, so ensure you have the Lombok plugin installed in your IDE for proper compilation.

## How to Run

1. **Build the project:**
   Clean and package the project into a JAR file
   ```bash
   mvn clean package
   ```
    The runnable JAR will be generated in the target/ directory:
   ```bash
   target/minesweeper-1.0-SNAPSHOT.jar
   ```

2. **Run the game:**
   ```bash
   java -jar target/minesweeper-1.0-SNAPSHOT.jar
   ```

3. **Run tests:**
   ```bash
   mvn test
   ```
## Test Coverage

This project enforces minimum 80% test coverage for both lines and branches using JaCoCo.
- Line Coverage: ≥ 80%
- Branch Coverage: ≥ 80%

If coverage falls below these thresholds, the build will fail during the verify phase:
   ```bash
      mvn verify
   ```
After tests run, a detailed coverage report is generated at:

   ```bash
      target/site/jacoco/index.html
   ```

## How to Play

1. Enter grid size (2-26)
2. Enter number of mines (max 35% of total squares)
3. Select squares to reveal using format like "A1", "B2", "C3"
4. Avoid mines and reveal all safe squares to win

## How to Debug
When debug mode is enabled, all cells containing mines are revealed in advance. 
To enable debug mode for the game, update the GameParameters configuration class.

```java
package com.charithds.config;

public class GameParameters {
    public static double MAX_MINE_DENSITY = 0.35;
    public static final boolean DEBUG_MODE = true; // Set to true to enable debug mode
}

```

## Project Structure

```
src/main/java/com/charithds/
├── Main.java                    # Entry point
├── config/
│   ├── DependencyManager.java   # Manages dependencies
│   └── GameParameters.java      # Game parameters
├── controller/
│   ├── GameController.java      # Game flow
│   └── ConsoleInputHandler.java # User input
├── service/
│   └── GameServiceImpl.java     # Game logic
├── model/
│   ├── Cell.java               # Cell data
│   └── MineField.java          # Game board
└── view/
    └── ConsoleView.java        # Display output
```

## Design

- **MVC pattern** - Separates game logic, display, and input
- **Interface-based design** - Easy to test and extend
- **Dependency injection** - Loose coupling between components
- **Minimal comments** - Code is written to be self-documenting with clear method and variable names for better readability

## Dependencies

- Lombok - Reduces boilerplate code
- JUnit 5 - Testing framework
- Mockito - Mocking for tests