import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class NumberGameApp extends Application {

    private GameLogic game;
    private Label feedbackLabel;
    private Label attemptsLabel;
    private Label scoreLabel;
    private TextField guessField;
    private Button guessButton;
    private Button playAgainButton;

    @Override
    public void start(Stage primaryStage) {
        game = new GameLogic();

        // Title
        Label titleLabel = new Label("GAME OF NUMBERS");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        // Instructions
        Label instructionLabel = new Label("Guess a number between 1 and 100");
        instructionLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #e0e0e0;");

        // Feedback Label
        feedbackLabel = new Label("Let's Play!");
        feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4CAF50; -fx-wrap-text: true;");
        feedbackLabel.setMaxWidth(350);

        // Score and Attempts HBox
        scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #FFD700;");
        
        attemptsLabel = new Label("Attempts: 0/" + game.getMaxAttempts());
        attemptsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #FF9800;");

        HBox statsBox = new HBox(40, scoreLabel, attemptsLabel);
        statsBox.setAlignment(Pos.CENTER);

        // Input area
        guessField = new TextField();
        guessField.setPromptText("Enter your guess (1-100)");
        guessField.setStyle("-fx-font-size: 16px; -fx-padding: 12px; -fx-control-inner-background: #2a2a2a; -fx-text-fill: #ffffff;");
        guessField.setPrefHeight(45);
        guessField.setPrefWidth(220);
        guessField.setOnKeyPressed(e -> {
            if (e.getCode().toString().equals("ENTER")) {
                handleGuess();
            }
        });

        // Buttons
        guessButton = new Button("SUBMIT GUESS");
        guessButton.setPrefWidth(150);
        guessButton.setPrefHeight(45);
        guessButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-border-radius: 5; -fx-background-radius: 5;");
        guessButton.setOnAction(e -> handleGuess());

        playAgainButton = new Button("PLAY AGAIN");
        playAgainButton.setPrefWidth(150);
        playAgainButton.setPrefHeight(45);
        playAgainButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10px; -fx-background-color: #2196F3; -fx-text-fill: white; -fx-border-radius: 5; -fx-background-radius: 5;");
        playAgainButton.setDisable(true);
        playAgainButton.setOnAction(e -> resetGame());

        HBox buttonBox = new HBox(15, guessButton, playAgainButton);
        buttonBox.setAlignment(Pos.CENTER);

        // Main container
        VBox root = new VBox(20);
        root.setStyle("-fx-background-color: #1a1a1a;");
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.TOP_CENTER);
        root.getChildren().addAll(
            titleLabel,
            instructionLabel,
            new Separator(),
            feedbackLabel,
            statsBox,
            new Separator(),
            guessField,
            buttonBox
        );

        Scene scene = new Scene(root, 500, 650);
        primaryStage.setTitle("Number Guessing Game");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        guessField.requestFocus();
    }

    private void handleGuess() {
        // Prevent guessing if game is already over
        if (game.isGameOver()) {
            return;
        }

        try {
            String input = guessField.getText().trim();
            if (input.isEmpty()) {
                feedbackLabel.setText("Please enter a number!");
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #FF5722;");
                return;
            }

            int guess = Integer.parseInt(input);
            
            if (guess < 1 || guess > 100) {
                feedbackLabel.setText("Please enter a number between 1 and 100!");
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #FF5722;");
                guessField.clear();
                return;
            }

            String feedback = game.checkGuess(guess);
            guessField.clear();
            
            if (feedback.contains("Correct")) {
                feedbackLabel.setText("SUCCESS! " + feedback);
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4CAF50;");
                guessButton.setDisable(true);
                playAgainButton.setDisable(false);
            } else if (feedback.contains("Too high")) {
                feedbackLabel.setText("TOO HIGH! Try a lower number");
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #FF9800;");
            } else if (feedback.contains("Too low")) {
                feedbackLabel.setText("TOO LOW! Try a higher number");
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2196F3;");
            } else {
                feedbackLabel.setText("GAME OVER! " + feedback);
                feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #FF5722;");
                guessButton.setDisable(true);
                playAgainButton.setDisable(false);
            }

            attemptsLabel.setText("Attempts: " + game.getAttempts() + "/" + game.getMaxAttempts());
            scoreLabel.setText("Score: " + game.getScore());

        } catch (NumberFormatException ex) {
            feedbackLabel.setText("Invalid input! Enter a number.");
            feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #FF5722;");
            guessField.clear();
        }
    }

    private void resetGame() {
        game.resetGame();
        feedbackLabel.setText("Let's Play!");
        feedbackLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4CAF50;");
        attemptsLabel.setText("Attempts: 0/" + game.getMaxAttempts());
        scoreLabel.setText("Score: " + game.getScore());
        guessField.clear();
        guessButton.setDisable(false);
        playAgainButton.setDisable(true);
        guessField.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}