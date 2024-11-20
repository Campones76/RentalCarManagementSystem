package io.github.campones76.rentalcarmanagementsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import io.github.campones76.rentalcarmanagementsystem.MainApp;

public class HomeController {

    @FXML
    private Button counterPageButton;

    @FXML
    private Button helloWorldPageButton;

    @FXML
    private Button page3Button;

    @FXML
    private Button page4Button;

    @FXML
    public void initialize() {
        counterPageButton.setOnAction(event -> MainApp.loadPage("CounterView"));
        helloWorldPageButton.setOnAction(event -> MainApp.loadPage("HelloWorldView"));
      //  page3Button.setOnAction(event -> MainApp.loadPage("Page3View"));
       // page4Button.setOnAction(event -> MainApp.loadPage("Page4View"));
    }
}

