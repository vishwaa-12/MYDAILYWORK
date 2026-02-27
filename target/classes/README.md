# Number Guessing Game

A modern JavaFX-based number guessing game with professional UI and engaging gameplay.

## Overview

Players try to guess a random number between 1 and 100. The game provides feedback on each guess and tracks attempts and score.

## Features

- **Dark Modern UI**: Professional dark theme with vibrant colors
- **Real-time Feedback**: Clear hints whether your guess is too high or too low
- **Score Tracking**: Bonus points for guessing correctly in fewer attempts
- **Attempt Counter**: Track your attempts against the maximum (5 attempts)
- **Play Again**: Reset and play multiple rounds
- **Input Validation**: Ensures valid number input (1-100)
- **Keyboard Support**: Press ENTER to submit your guess

## Game Rules

1. Guess a number between 1 and 100
2. You have **5 attempts** to guess correctly
3. After each guess, you'll receive feedback:
   - **TOO HIGH**: Your guess is higher than the target number
   - **TOO LOW**: Your guess is lower than the target number
   - **SUCCESS**: You guessed the correct number!
   - **GAME OVER**: You've exhausted all attempts

## Scoring System

```
Score = (Max Attempts - Used Attempts + 1) × 10
```

**Example:**

- Guess correctly on attempt 1 → Score: (5 - 1 + 1) × 10 = 50 points
- Guess correctly on attempt 3 → Score: (5 - 3 + 1) × 10 = 30 points
- Guess correctly on attempt 5 → Score: (5 - 5 + 1) × 10 = 10 points

## Project Structure

```
Task1/
├── README.md                # This file
├── pom.xml                  # Maven configuration with JavaFX dependencies
├── NumberGameApp.java       # Main UI and game controller
└── GameLogic.java          # Game logic and random number generation
```

## Technologies Used

- **JavaFX 21.0.1**: For modern GUI components
- **Java 11+**: Core programming language
- **Maven 3.6+**: Build and dependency management

## How to Run

### Prerequisites

- Java 11 or higher
- Maven 3.6.0 or higher

### Build and Run

```bash
cd D:\MYDAILYWORK\Task1

# Clean and compile
mvn clean javafx:run
```

The game window will open automatically with the gorgeous UI ready to play!

### Compile Only

```bash
mvn clean compile
```

### Package as JAR

```bash
mvn clean package -DskipTests
```

## File Descriptions

### NumberGameApp.java

- Main application class extending JavaFX `Application`
- Handles all UI components and styling
- Manages user interaction with buttons and text fields
- Updates game state and displays feedback in real-time

### GameLogic.java

- Core game logic and random number generation
- Tracks attempts, score, and game state
- Provides methods for checking guesses and resetting games
- Manages game-over conditions

## UI Styling

The game features a professional dark theme with:

- **Dark background**: #1a1a1a
- **Success color (Green)**: #4CAF50
- **Warning color (Orange)**: #FF9800
- **Info color (Blue)**: #2196F3
- **Error color (Red)**: #FF5722
- **Accent color (Gold)**: #FFD700

## Tips for Playing

1. **Start high or low**: Try 50 first to narrow down the range
2. **Use binary search**: Adjust by ~25 each time based on feedback
3. **Watch attempts**: You have only 5 guesses, use them wisely!
4. **Maximize score**: Try to guess in fewer attempts for higher scores
5. **Play multiple rounds**: Click "PLAY AGAIN" to challenge yourself

## Troubleshooting

### Red lines in VS Code

- These are IDE display issues, not real errors
- Your code compiles fine (Maven exit code: 0)
- Run: `Java: Clean Language Server Workspace` from command palette

### Port already in use

- Kill any running Java processes:
  ```bash
  taskkill /F /IM java.exe
  ```

### Maven dependency issues

- Clear Maven cache:
  ```bash
  mvn clean -U
  ```

## Future Enhancements

- [ ] Difficulty levels (different ranges/attempts)
- [ ] Leaderboard/high scores
- [ ] Sound effects and animations
- [ ] Multiplayer mode
- [ ] Theme customization
- [ ] Game statistics and analytics

## Author Notes

This is a learning project demonstrating:

- JavaFX GUI development
- Event handling and user interaction
- Game logic implementation
- Maven project structure and dependency management
- Professional UI/UX design principles

Enjoy the game!
