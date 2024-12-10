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
    private Button manageFleetButton;
    @FXML
    private Button manageCutomersButton;


    @FXML
    public void initialize() {
        homeButton.setOnAction(event -> MainApp.loadPage("HomeView"));
        addCustomerPageButton.setOnAction(event -> MainApp.loadPage("AddCustomerView"));
        addVehiclePageButton.setOnAction(event -> MainApp.loadPage("AddVehicleView"));
        //homeButton.setOnAction(event -> navigateTo("HomeView"));

        //aboutButton.setOnAction(event -> navigateTo("About"));
        //manageFleetButton.setOnAction(event -> navigateTo("ManageFleet"));
        //manageCutomersButton.setOnAction(event -> navigateTo("ManageCutomers"));
    }

    public void navigateTo(String page){
        try {
            // Load the target FXML file based on the page name
            String fxmlFile = "/io/github/campones76/rentalcarmanagementsystem/view/" + page + ".fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));

            // Load the new content
            Parent newPage = loader.load();

            // Replace the current content in the main scene
            Scene scene = homeButton.getScene(); // Assuming homeButton is part of the scene
            VBox root = (VBox) scene.getRoot(); // Replace the second child of the VBox
            root.getChildren().set(1, newPage); // Assuming the navbar is the first child

            System.out.println("Successfully navigated to: " + page);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to navigate to: " + page);
        }

    }
}
