package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB;
import io.github.campones76.rentalcarmanagementsystem.model.VehicleModel;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;
import java.util.Calendar;

public class EditVehicleController {

    @FXML
    private TextField makeField, modelField, licensePlateField, vinField, dailyRateField, engineDisplacementField, colourField, horsepowerField;

    @FXML
    private Spinner<Integer> yearSpinner;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private ComboBox<String> transmissionTypeComboBox;

    @FXML
    private ComboBox<String> fuelTypeComboBox;

    @FXML
    private ComboBox<String> locationComboBox;

    @FXML
    private VBox categoryVBox; // VBox to hold radio buttons for categories

    @FXML
    private Button submitButton, cancelButton;

    private Map<Integer, String> locationMap = new HashMap<>();
    private ToggleGroup categoryToggleGroup = new ToggleGroup(); // To group category radio buttons
    private Map<RadioButton, Integer> categoryMap = new HashMap<>(); // Map to link RadioButtons to category IDs
    private VehicleModel vehicleToEdit;

    // This method will initialize the controller with the vehicle to be edited
    public void initData(VehicleModel vehicle) {
        this.vehicleToEdit = vehicle;

        // Set fields with existing vehicle data
        makeField.setText(vehicle.getMake());
        modelField.setText(vehicle.getModel());
        yearSpinner.getValueFactory().setValue(vehicle.getYear());
        licensePlateField.setText(vehicle.getLicensePlate());
        vinField.setText(vehicle.getVin()); // Ensure this line is setting the value correctly
        dailyRateField.setText(String.valueOf(vehicle.getDailyRate())); // Ensure dailyRate is properly converted to string
        engineDisplacementField.setText(vehicle.getEngineDisplacement()); // Ensure the value is being set here
        colourField.setText(vehicle.getColour()); // Ensure the colour is correctly passed and set
        horsepowerField.setText(String.valueOf(vehicle.getHorsepower())); // Make sure this value is being correctly passed and set
        statusComboBox.setValue(vehicle.getStatus());
        fuelTypeComboBox.setValue(vehicle.getFuelType());
        transmissionTypeComboBox.setValue(vehicle.getTransmissionType());
        locationComboBox.setValue(vehicle.getLocation());

        // Load categories and pre-select the one associated with the vehicle
        loadCategories(vehicle.getCategoryId());
    }

    @FXML
    public void initialize() {
        statusComboBox.getItems().addAll("available", "rented", "under maintenance", "decommissioned");
        transmissionTypeComboBox.getItems().addAll("Manual Transmission (MT)", "Automatic Transmission (AT)", "DSG - Automated Manual Transmission (AM)", "SMG - Automated Manual Transmission (AM)");
        fuelTypeComboBox.getItems().addAll("Diesel", "Petrol", "Gasoline", "Electricity",  "LPG", "Hydrogen");
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        yearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, currentYear, currentYear));
        loadLocationComboBox();
        loadCategories(0);
        submitButton.setOnAction(event -> saveVehicleToDatabase());

    }

    private void loadLocationComboBox() {
        String query = "SELECT location_id, name FROM Locations";
        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement statement = connection.prepareStatement(query);
             var resultSet = statement.executeQuery()) {

            locationComboBox.getItems().clear();
            locationMap.clear();

            while (resultSet.next()) {
                int locationId = resultSet.getInt("location_id");
                String locationName = resultSet.getString("name");
                locationMap.put(locationId, locationName);
                locationComboBox.getItems().add(locationName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCategories(int selectedCategoryId) {
        String query = "SELECT category_id, category_name, description FROM Categories";
        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement statement = connection.prepareStatement(query);
             var resultSet = statement.executeQuery()) {

            categoryVBox.getChildren().clear();
            categoryMap.clear();

            while (resultSet.next()) {
                int categoryId = resultSet.getInt("category_id");
                String categoryName = resultSet.getString("category_name");
                String description = resultSet.getString("description");

                RadioButton radioButton = new RadioButton(categoryName + " - " + description);
                radioButton.setToggleGroup(categoryToggleGroup);
                categoryMap.put(radioButton, categoryId);
                categoryVBox.getChildren().add(radioButton);

                // Pre-select the category that matches the vehicle's category
                if (categoryId == selectedCategoryId) {
                    radioButton.setSelected(true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveVehicleToDatabase() {
        String make = makeField.getText();
        String model = modelField.getText();
        Integer year = yearSpinner.getValue();
        String licensePlate = licensePlateField.getText();
        String vin = vinField.getText();
        String dailyRate = dailyRateField.getText();
        String engineDisplacement = engineDisplacementField.getText();
        String colour = colourField.getText();
        String horsepower = horsepowerField.getText();
        String status = statusComboBox.getValue();
        String fuelType = fuelTypeComboBox.getValue();
        String transmissionType = transmissionTypeComboBox.getValue();
        String locationName = locationComboBox.getValue();
        Integer categoryId = categoryMap.get(categoryToggleGroup.getSelectedToggle());

        Integer locationId = getLocationIdByName(locationName);

        String updateSQL = "UPDATE Vehicles SET make = ?, model = ?, year = ?, license_plate = ?, vin = ?, daily_rate = ?, engine_displacement = ?, colour = ?, horsepower = ?, " +
                "status = ?, fuel_type = ?, transmission_type = ?, location_id = ?, category_id = ? WHERE vehicle_id = ?";

        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {

            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            preparedStatement.setInt(3, year);
            preparedStatement.setString(4, licensePlate);
            preparedStatement.setString(5, vin);
            preparedStatement.setBigDecimal(6, new java.math.BigDecimal(dailyRate));
            preparedStatement.setString(7, engineDisplacement);
            preparedStatement.setString(8, colour);
            preparedStatement.setInt(9, Integer.parseInt(horsepower));
            preparedStatement.setString(10, status);
            preparedStatement.setString(11, fuelType);
            preparedStatement.setString(12, transmissionType);
            preparedStatement.setInt(13, locationId);
            preparedStatement.setInt(14, categoryId);
            preparedStatement.setInt(15, vehicleToEdit.getId());

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println("Vehicle updated successfully. Rows affected: " + rowsAffected);

            // Close or notify the user that the update was successful
            closeWindow();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Integer getLocationIdByName(String locationName) {
        for (Map.Entry<Integer, String> entry : locationMap.entrySet()) {
            if (entry.getValue().equals(locationName)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void closeWindow() {
        // Code to close the edit window
        System.out.println("Closing the edit window.");
    }

    @FXML
    private void handleSave() {
        saveVehicleToDatabase();
    }

    @FXML
    private void handleCancel() {
        closeWindow();
    }
}
