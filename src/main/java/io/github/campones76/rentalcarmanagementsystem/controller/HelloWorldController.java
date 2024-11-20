package io.github.campones76.rentalcarmanagementsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import io.github.campones76.rentalcarmanagementsystem.MainApp;

public class HelloWorldController {

    @FXML
    private Label helloLabel;

    @FXML
    private Button backButton;

    @FXML
    public void initialize() {
        helloLabel.setText("Hello World!");

        backButton.setOnAction(event -> MainApp.loadPage("HomeView"));
    }
}

