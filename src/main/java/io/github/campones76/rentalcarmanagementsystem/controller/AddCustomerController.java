package io.github.campones76.rentalcarmanagementsystem.controller;

import io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB;
import io.github.campones76.rentalcarmanagementsystem.util.NotificationBuilderUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDate;


public class AddCustomerController {
    @FXML
    private TextField firstNameField, lastNameField, emailField, phoneField, addressField, licenseNumberField;

    @FXML
    private DatePicker dobField;

    @FXML
    private Button submitbutton;

    @FXML
    private Button cancelButton;

    @FXML
    public void initialize() {
        submitbutton.setOnAction(event->addUser());
        cancelButton.setOnAction(event -> goBack());
    }

    /*private void addUser() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();
        String licenseNumber = licenseNumberField.getText();
        String dob = dobField.getValue() != null ? dobField.getValue().toString() : null;




    }*/

    private void addUser() {
        /*String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String licenseNumber = licenseNumberField.getText();*/
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();
        String licenseNumber = licenseNumberField.getText();
        String dob = dobField.getValue() != null ? dobField.getValue().toString() : null;

        String insertSQL = "INSERT INTO Customers (first_name, last_name, email, phone, address, license_number, date_of_birth) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(ConnectionDB.connectionString);
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, phone);
            preparedStatement.setString(5, address);
            preparedStatement.setString(6, licenseNumber);
            preparedStatement.setString(7, dob);

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println("User added successfully. Rows affected: " + rowsAffected);
            NotificationBuilderUtil.showNotification("Success! :D", "Customer added successfully. Rows affected: " + rowsAffected, "");


            // Clear the fields after saving
            firstNameField.clear();
            lastNameField.clear();
            emailField.clear();
            phoneField.clear();
            licenseNumberField.clear();
            addressField.clear();
            dobField.setValue(null); // clears datepicker field

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void goBack() {
        io.github.campones76.rentalcarmanagementsystem.MainApp.loadPage("HomeView");
    }
}


