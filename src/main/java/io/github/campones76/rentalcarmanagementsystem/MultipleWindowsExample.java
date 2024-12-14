package io.github.campones76.rentalcarmanagementsystem;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MultipleWindowsExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Button to open first window
        Button button1 = new Button("Open Window 1");
        button1.setOnAction(event -> openWindow("Window 1", "This is the content of Window 1"));

        // Button to open second window
        Button button2 = new Button("Open Window 2");
        button2.setOnAction(event -> openWindow("Window 2", "This is the content of Window 2"));

        StackPane root = new StackPane(button1, button2);
        button2.setTranslateY(50); // Position the buttons
        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("Main Window");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to create and show a new window
    private void openWindow(String title, String message) {
        Stage newStage = new Stage();
        StackPane pane = new StackPane(new Button(message)); // Replace with desired content
        Scene scene = new Scene(pane, 200, 100);

        newStage.setTitle(title);
        newStage.setScene(scene);
        newStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
