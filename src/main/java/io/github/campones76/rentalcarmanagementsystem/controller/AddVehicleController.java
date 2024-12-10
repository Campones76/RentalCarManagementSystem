package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB;
import io.github.campones76.rentalcarmanagementsystem.util.NotificationBuilderUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;
import java.util.Calendar;

public class AddVehicleController {

    @FXML
    private TextField makeField, modelField, licensePlateField, vinField, dailyRateField;

    @FXML
    private Spinner<Integer> yearSpinner;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private ComboBox<String> locationComboBox;

    @FXML
    private VBox categoryVBox; // VBox to hold radio buttons for categories

    @FXML
    private Button submitButton, cancelButton;

    private Map<Integer, String> locationMap = new HashMap<>();
    private ToggleGroup categoryToggleGroup = new ToggleGroup(); // To group category radio buttons
    private Map<RadioButton, Integer> categoryMap = new HashMap<>(); // Map to link RadioButtons to category IDs

    @FXML
    public void initialize() {
        statusComboBox.getItems().addAll("available", "rented", "under maintenance", "decommissioned");

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        yearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, currentYear, currentYear));
        loadLocationComboBox();
        loadCategories();

        submitButton.setOnAction(event -> addVehicle());
        cancelButton.setOnAction(event -> goBack());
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

    private void loadCategories() {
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
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addVehicle() {
        String make = makeField.getText();
        String model = modelField.getText();
        Integer year = yearSpinner.getValue();
        String licensePlate = licensePlateField.getText();
        String vin = vinField.getText();
        String dailyRate = dailyRateField.getText();
        String status = statusComboBox.getValue();
        String selectedLocationName = locationComboBox.getValue();
        RadioButton selectedCategoryButton = (RadioButton) categoryToggleGroup.getSelectedToggle();
        Integer selectedCategoryId = selectedCategoryButton != null ? categoryMap.get(selectedCategoryButton) : null;

        if (!validateFields(make, model, year, licensePlate, vin, dailyRate, status, selectedLocationName, selectedCategoryId)) {
            System.out.println("VALIDATION FAILED");
            return;
        }

        Integer locationId = getLocationIdByName(selectedLocationName);

        String insertSQL = "INSERT INTO Vehicles (make, model, year, license_plate, vin, daily_rate, status, location_id, category_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            preparedStatement.setInt(3, year);
            preparedStatement.setString(4, licensePlate);
            preparedStatement.setString(5, vin);
            preparedStatement.setBigDecimal(6, new java.math.BigDecimal(dailyRate));
            preparedStatement.setString(7, status);
            preparedStatement.setInt(8, locationId);
            preparedStatement.setInt(9, selectedCategoryId);

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println("Vehicle added successfully. Rows affected: " + rowsAffected);

            NotificationBuilderUtil.showNotification("Success", "Vehicle added successfully.", "");
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            NotificationBuilderUtil.showNotification("Error", "Failed to add the vehicle.", "");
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

    private boolean validateFields(String make, String model, Integer year, String licensePlate, String vin,
                                   String dailyRate, String status, String locationName, Integer categoryId) {
        try {
            if (make == null || make.trim().isEmpty() ||
                    model == null || model.trim().isEmpty() ||
                    year == null ||
                    licensePlate == null || licensePlate.trim().isEmpty() ||
                    vin == null || vin.trim().isEmpty() ||
                    dailyRate == null || dailyRate.trim().isEmpty() ||
                    status == null || status.trim().isEmpty() ||
                    locationName == null || locationName.trim().isEmpty() ||
                    categoryId == null) {
                return false;
            }

            new java.math.BigDecimal(dailyRate);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void clearFields() {
        makeField.clear();
        modelField.clear();
        yearSpinner.getValueFactory().setValue(Calendar.getInstance().get(Calendar.YEAR));
        licensePlateField.clear();
        vinField.clear();
        dailyRateField.clear();
        statusComboBox.setValue(null);
        locationComboBox.setValue(null);
        categoryToggleGroup.selectToggle(null);
    }

    private void goBack() {
        io.github.campones76.rentalcarmanagementsystem.MainApp.loadPage("HomeView");
    }
}
