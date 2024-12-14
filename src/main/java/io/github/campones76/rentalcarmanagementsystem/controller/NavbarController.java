package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.MainApp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class NavbarController {
    @FXML
    private Button homeButton;
    @FXML
    private Button addCustomerPageButton;
    @FXML
    private Button addVehiclePageButton;
    @FXML
    private Button aboutButton;
    @FXML
    private Button manageFleetPageButton;
    @FXML
    private Button manageCutomersButton;


    @FXML
    public void initialize() {
        homeButton.setOnAction(event -> MainApp.loadPage("HomeView"));
        addCustomerPageButton.setOnAction(event -> MainApp.loadPage("AddCustomerView"));
        addVehiclePageButton.setOnAction(event -> MainApp.loadPage("AddVehicleView"));
        //homeButton.setOnAction(event -> navigateTo("HomeView"));

        //aboutButton.setOnAction(event -> navigateTo("About"));
        manageFleetPageButton.setOnAction(event -> MainApp.loadPage("ManageFleetView"));
        //manageCutomersButton.setOnAction(event -> navigateTo("ManageCutomers"));
    }
}
