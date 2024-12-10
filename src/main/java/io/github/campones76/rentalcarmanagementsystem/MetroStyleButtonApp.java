package io.github.campones76.rentalcarmanagementsystem;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class MetroStyleButtonApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create an icon
        Image iconImage = new Image("file:icon.png"); // Replace with your icon file path
        ImageView icon = new ImageView(iconImage);
        icon.setFitWidth(32); // Set icon size
        icon.setFitHeight(32);

        // Create a square button
        Button squareButton = new Button("Icon Button", icon);
        squareButton.setStyle(
                "-fx-background-color: #0078D7;" + // Metro blue
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-radius: 0;" +
                        "-fx-background-radius: 0;" +
                        "-fx-pref-width: 100px;" + // Square button
                        "-fx-pref-height: 100px;" +
                        "-fx-alignment: center;"
        );

        // Adjust layout to align icon on top of the text
        squareButton.setGraphicTextGap(5); // Space between icon and text

        // Add hover effect
        squareButton.setOnMouseEntered(e -> squareButton.setStyle(
                "-fx-background-color: #005A9E;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-radius: 0;" +
                        "-fx-background-radius: 0;" +
                        "-fx-pref-width: 100px;" +
                        "-fx-pref-height: 100px;" +
                        "-fx-alignment: center;"
        ));
        squareButton.setOnMouseExited(e -> squareButton.setStyle(
                "-fx-background-color: #0078D7;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-radius: 0;" +
                        "-fx-background-radius: 0;" +
                        "-fx-pref-width: 100px;" +
                        "-fx-pref-height: 100px;" +
                        "-fx-alignment: center;"
        ));

        HBox root = new HBox(10, squareButton);
        root.setStyle("-fx-padding: 20; -fx-background-color: #ffffff;");
        Scene scene = new Scene(root, 400, 200);

        primaryStage.setTitle("Square Button with Icon");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
