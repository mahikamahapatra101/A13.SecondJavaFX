import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import java.util.Random;

public class ButtonGame extends Application {

    private int score = 0;
    private Label scoreLabel = new Label("Score: 0");
    private Button exitButton = new Button("Exit");
    private Button[] buttons = new Button[9];
    private Random rand = new Random();

    @Override
    public void start(final Stage stage) {
        BorderPane root = new BorderPane();
        Pane gamePane = new Pane();

        root.setTop(scoreLabel);
        root.setBottom(exitButton);
        root.setCenter(gamePane);

        exitButton.setOnAction(e -> stage.close());

        for (int i = 0; i < 9; i++) {
            if (i == 0) {
                buttons[i] = new Button("Click me!");
            } else {
                buttons[i] = new Button("Click me?");
            }
            gamePane.getChildren().add(buttons[i]);
        }

        //button click actions
        buttons[0].setOnAction(e -> {
            score++;
            scoreLabel.setText("Score: " + score);
            scrambleButtons(rand, buttons);
            exitButton.requestFocus();
        });

        for (int i = 1; i < 9; i++) {
            buttons[i].setOnAction(e -> {
                score--;
                scoreLabel.setText("Score: " + score);
                scrambleButtons(rand, buttons);
                exitButton.requestFocus();
            });
        }

        Scene scene = new Scene(root, 600, 500);
        stage.setTitle("ButtonGame");
        stage.setScene(scene);
        stage.show();

        scrambleButtons(rand, buttons);
        exitButton.requestFocus();
    }

    private void scrambleButtons(Random rand, Button[] buttons) {
    
        for (int i = 0; i < buttons.length; i++) {
            //access the button at the current index
            buttons[i].setLayoutX(rand.nextInt(501));
            buttons[i].setLayoutY(rand.nextInt(401));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}