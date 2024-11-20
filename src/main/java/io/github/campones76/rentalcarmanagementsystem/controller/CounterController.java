package io.github.campones76.rentalcarmanagementsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import io.github.campones76.rentalcarmanagementsystem.model.CounterModel;
import io.github.campones76.rentalcarmanagementsystem.MainApp;

public class CounterController {

    @FXML
    private Label counterLabel;

    @FXML
    private Button incrementButton;

    @FXML
    private Button backButton;

    private CounterModel counterModel = new CounterModel();

    @FXML
    public void initialize() {
        counterLabel.setText(String.valueOf(counterModel.getCount()));

        incrementButton.setOnAction(event -> {
            counterModel.increment();
            counterLabel.setText(String.valueOf(counterModel.getCount()));
        });

        backButton.setOnAction(event -> MainApp.loadPage("HomeView"));
    }
}
