package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.model.VehicleModel;
import io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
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
    private TableColumn<VehicleModel, Void> editColumn;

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

        // Set up the "Edit" button in the editColumn
        editColumn.setCellFactory(param -> new TableCell<VehicleModel, Void>() {
            private final Button editButton = new Button("Edit");

            {
                editButton.setOnAction(event -> {
                    // Get the selected vehicle in the table
                    VehicleModel selectedVehicle = getTableView().getItems().get(getIndex());
                    // Open the edit screen with the selected vehicle data
                    openEditVehicleScreen(selectedVehicle);
                });
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(editButton);
                }
            }
        });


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

        String query = "SELECT \n" +
                "    v.vehicle_id, \n" +
                "    v.make, \n" +
                "    v.model, \n" +
                "    v.colour, \n" +
                "    v.transmission_type, \n" +
                "    v.fuel_type, \n" +
                "    v.engine_displacement, \n" +
                "    v.horsepower, \n" +
                "    v.year, \n" +
                "    v.license_plate, \n" +
                "    v.vin, \n" +
                "    v.daily_rate, \n" +
                "    v.status, \n" +
                "    v.location_id, \n" +
                "    v.category_id,\n" +
                "    l.name AS location\n" +
                "FROM Vehicles v \n" +
                "LEFT JOIN Locations l ON v.location_id = l.location_id\n" +
                "ORDER BY v.vehicle_id \n" +
                "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY\n";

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
                            resultSet.getString("colour"),
                            resultSet.getString("transmission_type"),
                            resultSet.getString("fuel_type"),
                            resultSet.getString("engine_displacement"),
                            resultSet.getInt("horsepower"),
                            resultSet.getInt("year"),
                            resultSet.getString("license_plate"),
                            resultSet.getString("vin"),
                            resultSet.getBigDecimal("daily_rate"),
                            resultSet.getString("status"),
                            resultSet.getString("location"),  // Ensure 'location' is a valid field name
                            resultSet.getInt("category_id")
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


    private void openEditVehicleScreen(VehicleModel selectedVehicle) {
        try {
            // Load the FXML for the Edit Vehicle screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditVehicleView.fxml"));
            Parent root = loader.load();

            // Get the controller for the Edit Vehicle screen
            EditVehicleController editController = loader.getController();

            // Pass the selected vehicle data to the EditVehicleController
            editController.initData(selectedVehicle);

            // Create a new Stage (window) for editing the vehicle
            Stage stage = new Stage();
            stage.setTitle("Edit Vehicle");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   /*/ private void goBack() {
        io.github.campones76.rentalcarmanagementsystem.MainApp.loadPage("HomeView");
    }*/
}
