package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.model.VehicleModel;
import io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.connectionString;

public class ManageFleetController {
    @FXML
    private TableView<VehicleModel> vehicleTable;

    @FXML
    private TableColumn<VehicleModel, Integer> idColumn;

    @FXML
    private TableColumn<VehicleModel, String> makeColumn, modelColumn, licensePlateColumn, statusColumn, locationColumn;

    @FXML
    private TableColumn<VehicleModel, Integer> yearColumn;

    @FXML
    private Button previousButton, nextButton; //cancelButton

    @FXML
    private Label pageLabel;

    private ObservableList<VehicleModel> vehicleList = FXCollections.observableArrayList();
    private int currentPage = 1;
    private int rowsPerPage = 10;


    @FXML
    public void initialize() {
        // Map TableView columns to VehicleModel fields
        idColumn.setCellValueFactory(data -> data.getValue().idProperty().asObject());
        makeColumn.setCellValueFactory(data -> data.getValue().makeProperty());
        modelColumn.setCellValueFactory(data -> data.getValue().modelProperty());
        yearColumn.setCellValueFactory(data -> data.getValue().yearProperty().asObject());
        licensePlateColumn.setCellValueFactory(data -> data.getValue().licensePlateProperty());
        statusColumn.setCellValueFactory(data -> data.getValue().statusProperty());
        locationColumn.setCellValueFactory(data -> data.getValue().locationProperty());
       // cancelButton.setOnAction(event -> goBack());

        // Load initial page
        loadPage(currentPage);

        // Set up button actions
        previousButton.setOnAction(event -> {
            if (currentPage > 1) {
                currentPage--;
                loadPage(currentPage);
            }
        });

        nextButton.setOnAction(event -> {
            currentPage++;
            loadPage(currentPage);
        });
    }

    private void loadPage(int page) {
        //rowsPerPage = Math.max(rowsPerPage, 1);

        vehicleList.clear();
        int offset = (page - 1) * rowsPerPage;

        String query = "SELECT v.vehicle_id, v.make, v.model, v.year, v.license_plate, v.status, l.name AS location " +
                "FROM Vehicles v " +
                "LEFT JOIN Locations l ON v.location_id = l.location_id " +
                "ORDER BY v.vehicle_id " +
                "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (Connection connection = DriverManager.getConnection(connectionString);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, offset);
            statement.setInt(2, rowsPerPage);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    VehicleModel vehicle = new VehicleModel(
                            resultSet.getInt("vehicle_id"),
                            resultSet.getString("make"),
                            resultSet.getString("model"),
                            resultSet.getInt("year"),
                            resultSet.getString("license_plate"),
                            resultSet.getString("status"),
                            resultSet.getString("location")
                    );
                    vehicleList.add(vehicle);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        vehicleTable.setItems(vehicleList);
        pageLabel.setText("Page " + page);
    }
   /*/ private void goBack() {
        io.github.campones76.rentalcarmanagementsystem.MainApp.loadPage("HomeView");
    }*/
}
