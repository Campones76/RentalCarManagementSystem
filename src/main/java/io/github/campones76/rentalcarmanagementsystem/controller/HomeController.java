package io.github.campones76.rentalcarmanagementsystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import io.github.campones76.rentalcarmanagementsystem.MainApp;

public class HomeController {

    @FXML
    private Button addCustomerPageButton;

    @FXML
    private Button addVehiclePageButton;

    @FXML
    private Button ManageFleetPageButton;

    @FXML
    private Button page4Button;

    @FXML
    public void initialize() {
        addCustomerPageButton.setOnAction(event -> MainApp.loadPage("AddCustomerView"));
        addVehiclePageButton.setOnAction(event -> MainApp.loadPage("AddVehicleView"));
        ManageFleetPageButton.setOnAction(event -> MainApp.loadPage("ManageFleetView"));
    }
}

