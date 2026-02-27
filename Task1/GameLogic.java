import java.util.Random;

public class GameLogic {
    private int number;
    private int attempts;
    private final int maxAttempts = 5;
    private int score;

    private Random random;

    public GameLogic() {
        random = new Random();
        resetGame();
        score = 0;
    }

    public void resetGame() {
        number = random.nextInt(100) + 1; // 1-100
        attempts = 0;
        score = 0; // Reset score for new game
    }

    public String checkGuess(int guess) {
        attempts++;
        if (guess == number) {
            score += (maxAttempts - attempts + 1) * 10;
            return "Correct! You guessed in " + attempts + " attempts.";
        } else if (guess > number) {
            if (attempts >= maxAttempts) return "Too high! Game over! The number was " + number;
            return "Too high!";
        } else {
            if (attempts >= maxAttempts) return "Too low! Game over! The number was " + number;
            return "Too low!";
        }
    }

    public boolean isGameOver() {
        return attempts >= maxAttempts;
    }

    public int getScore() {
        return score;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getNumber() {
        return number;
    }
}