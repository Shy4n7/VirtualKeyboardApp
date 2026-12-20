import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class AstronomyQuiz extends Application {
    private List<AstronomyQuestion> questions;
    private int currentQuestionIndex;
    private int correctAnswers;
    private int timeLimit;
    private Timer timer;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Astronomy Quiz");

        initializeQuestions();
        displayQuestion();

        primaryStage.show();
    }

    private void initializeQuestions() {
        questions = new ArrayList<>();
        questions.add(new AstronomyQuestion("What is the largest planet in our solar system?", "Jupiter"));
        questions.add(new AstronomyQuestion("What is the brightest star in the night sky?", "Sirius"));
        questions.add(new AstronomyQuestion("What is the farthest planet from the Sun?", "Neptune"));
        // Add more questions as needed
    }

    private void displayQuestion() {
        if (currentQuestionIndex < questions.size()) {
            AstronomyQuestion currentQuestion = questions.get(currentQuestionIndex);
            Label questionLabel = new Label(currentQuestion.getQuestion());
            TextField answerTextField = new TextField();
            Button submitButton = new Button("Submit");
            submitButton.setOnAction(e -> checkAnswer(answerTextField.getText(), currentQuestion));

            HBox hBox = new HBox(questionLabel, answerTextField, submitButton);
            hBox.setSpacing(10);
            hBox.setAlignment(Pos.CENTER);

            VBox vBox = new VBox(hBox);
            vBox.setSpacing(10);
            vBox.setAlignment(Pos.CENTER);

            BorderPane root = new BorderPane();
            root.setCenter(vBox);

            Scene scene = new Scene(root, 400, 300);
            primaryStage.setScene(scene);

            startTimer(timeLimit);

            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(2), questionLabel);
            fadeTransition.setFromValue(0.0);
            fadeTransition.setToValue(1.0);
            fadeTransition.setAutoReverse(false);
            fadeTransition.setCycleCount(1);
            fadeTransition.play();

            answerTextField.requestFocus();
        } else {
            showResults();
        }
    }

    private void startTimer(int timeLimit) {
        this.timeLimit = timeLimit;
        timer = new Timer();
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                timeLimit--;
                if (timeLimit <= 0) {
                    timer.cancel();
                    showResults();
                }
            }
        };
        timer.schedule(timerTask, 0, 1000);
    }

    private void checkAnswer(String userAnswer, AstronomyQuestion question) {
        if (userAnswer.equalsIgnoreCase(question.getAnswer())) {
            correctAnswers++;
        }
        currentQuestionIndex++;
        if (currentQuestionIndex < questions.size()) {
            displayQuestion();
        } else {
            timer.cancel();
            showResults();
        }
    }

    private void showResults() {
        Label resultsLabel = new Label("Quiz Complete! You got " + correctAnswers + " out of " + questions.size() + " questions correct.");
        Button restartButton = new Button("Restart");
        restartButton.setOnAction(e -> restartQuiz());

        VBox vBox = new VBox(resultsLabel, restartButton);
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.CENTER);

        Stage resultsStage = new Stage();
        resultsStage
