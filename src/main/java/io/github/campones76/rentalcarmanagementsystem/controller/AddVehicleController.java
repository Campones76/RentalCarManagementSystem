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
import java.util.regex.Pattern;

public class AddVehicleController {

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

    @FXML
    public void initialize() {
        statusComboBox.getItems().addAll("available", "rented", "under maintenance", "decommissioned");
        transmissionTypeComboBox.getItems().addAll("Manual Transmission (MT)", "Automatic Transmission (AT)", "DSG - Automated Manual Transmission (AM)", "SMG - Automated Manual Transmission (AM)");
        fuelTypeComboBox.getItems().addAll("Diesel", "Petrol", "Gasoline", "Electricity",  "LPG", "Hydrogen");
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        yearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, currentYear, currentYear));
        loadLocationComboBox();
        loadCategories();
        restrictHorsePowerTextFieldToInt(horsepowerField);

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

    private void restrictHorsePowerTextFieldToInt(TextField textField){
        Pattern intPattern = Pattern.compile("\\d*");
        TextFormatter<String> formatter = new TextFormatter<>(change -> {
           String newHorsePowerText = change.getControlNewText();
           return intPattern.matcher(newHorsePowerText).matches() ? change : null;
        });
        textField.setTextFormatter(formatter);
    }

    private void addVehicle() {
        String make = makeField.getText();
        String model = modelField.getText();
        Integer year = yearSpinner.getValue();
        String licensePlate = licensePlateField.getText();
        String vin = vinField.getText();
        String dailyRate = dailyRateField.getText();
        String engine_displacement = engineDisplacementField.getText();
        String colour = colourField.getText();
        String horsepower = horsepowerField.getText();
        String status = statusComboBox.getValue();
        String fuel_type = fuelTypeComboBox.getValue();
        String transmission_type = transmissionTypeComboBox.getValue();
        String selectedLocationName = locationComboBox.getValue();
        RadioButton selectedCategoryButton = (RadioButton) categoryToggleGroup.getSelectedToggle();
        Integer selectedCategoryId = selectedCategoryButton != null ? categoryMap.get(selectedCategoryButton) : null;

        if (!validateFields(make, model, colour, fuel_type,transmission_type, engine_displacement, horsepower, year, licensePlate, vin, dailyRate, status, selectedLocationName, selectedCategoryId)) {
            System.out.println("VALIDATION FAILED");
            return;
        }

        Integer locationId = getLocationIdByName(selectedLocationName);

        String insertSQL = "INSERT INTO Vehicles (make, model, fuel_type, transmission_type, year, license_plate, vin, daily_rate, engine_displacement, colour, horsepower, status, location_id, category_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            preparedStatement.setString(3, fuel_type);
            preparedStatement.setString(4, transmission_type);
            preparedStatement.setInt(5, year);
            preparedStatement.setString(6, licensePlate);
            preparedStatement.setString(7, vin);
            preparedStatement.setBigDecimal(8, new java.math.BigDecimal(dailyRate));
            preparedStatement.setString(9, engine_displacement);
            preparedStatement.setString(10, colour);
            preparedStatement.setInt(11, Integer.parseInt(horsepower));
            preparedStatement.setString(12, status);
            preparedStatement.setInt(13, locationId);
            preparedStatement.setInt(14, selectedCategoryId);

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

    private boolean validateFields(String make, String model, String colour, String fuel_type,String transmission_type, String engine_displacement, String horsepower, Integer year, String licensePlate, String vin,
                                   String dailyRate, String status, String locationName, Integer categoryId) {
        try {
            if (make == null || make.trim().isEmpty() ||
                    model == null || model.trim().isEmpty() ||
                    colour == null || colour.trim().isEmpty() ||
                    fuel_type == null || fuel_type.trim().isEmpty() ||
                    transmission_type == null || transmission_type.trim().isEmpty() ||
                    engine_displacement == null || engine_displacement.trim().isEmpty() ||
                    horsepower == null || horsepower.trim().isEmpty() ||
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
            Integer.parseInt(horsepower); // Basically ensures that horsepower is a valid int
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void clearFields() {
        makeField.clear();
        modelField.clear();
        colourField.clear();
        fuelTypeComboBox.setValue(null);
        transmissionTypeComboBox.setValue(null);
        yearSpinner.getValueFactory().setValue(Calendar.getInstance().get(Calendar.YEAR));
        licensePlateField.clear();
        vinField.clear();
        dailyRateField.clear();
        engineDisplacementField.clear();
        horsepowerField.clear();
        statusComboBox.setValue(null);
        locationComboBox.setValue(null);
        categoryToggleGroup.selectToggle(null);
    }

    private void goBack() {
        io.github.campones76.rentalcarmanagementsystem.MainApp.loadPage("HomeView");
    }
}
