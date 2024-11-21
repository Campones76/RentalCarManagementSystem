package io.github.campones76.rentalcarmanagementsystem.backend.DB;

import java.sql.*;
import java.sql.SQLException;

import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.DATABASE_NAME;
import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.connectionString;

public class CreateDB {
    public static void main(String[] args) {
        createDatabaseAndTablesIfNotExists();

    }

    public static void createDatabaseAndTablesIfNotExists() {
        createDatabase();
        createTables();
    }

    public static void createDatabase() {
        try(Connection connection = DriverManager.getConnection(connectionString);
        Statement statement = connection.createStatement()){
            //Check if DB alread exists
            String CheckIfDBExistsSQL = "SELECT COUNT(*) AS db_count FROM sys.databases WHERE name = '"+ DATABASE_NAME +"'";
            ResultSet resultSet = statement.executeQuery(CheckIfDBExistsSQL);
            resultSet.next();
            int db_count = resultSet.getInt("db_count");

            if (db_count == 0) {
                //DB doesn't exist, so create it
                String createDatabaseSQL = "CREATE DATABASE " + DATABASE_NAME;
                statement.execute(createDatabaseSQL);
                System.out.println("New database created: " + DATABASE_NAME);
            } else {
                System.out.println("Using existing database: " + DATABASE_NAME);
            }

        }catch (SQLException e){
            //e.printStackTrace();
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void createTables() {
        // Array of table names and corresponding SQL for creating them
        String[] tableNames = {"Customers", "Locations", "Staff", "Vehicles", "Bookings", "Payments"};
        String[] createTableSQLs = {
                "CREATE TABLE Customers (\n"
                        + "customer_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "first_name NVARCHAR(50) NOT NULL,\n"
                        + "last_name NVARCHAR(50) NOT NULL,\n"
                        + "email NVARCHAR(100) UNIQUE,\n"
                        + "phone NVARCHAR(15),\n"
                        + "address NVARCHAR(255),\n"
                        + "license_number NVARCHAR(20) UNIQUE,\n"
                        + "date_of_birth DATE\n"
                        + ")",

                "CREATE TABLE Locations (\n"
                        + "location_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "name NVARCHAR(100) NOT NULL,\n"
                        + "address NVARCHAR(255),\n"
                        + "phone NVARCHAR(15),\n"
                        + "operating_hours NVARCHAR(100)\n"
                        + ")",

                "CREATE TABLE Staff (\n"
                        + "staff_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "first_name NVARCHAR(50) NOT NULL,\n"
                        + "last_name NVARCHAR(50) NOT NULL,\n"
                        + "email NVARCHAR(100) UNIQUE,\n"
                        + "phone NVARCHAR(15),\n"
                        + "role NVARCHAR(20) NOT NULL,\n"
                        + "location_id INT NOT NULL,\n"
                        + "FOREIGN KEY (location_id) REFERENCES Locations(location_id)\n"
                        + ")",

                "CREATE TABLE Vehicles (\n"
                        + "vehicle_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "make NVARCHAR(50) NOT NULL,\n"
                        + "model NVARCHAR(50) NOT NULL,\n"
                        + "year INT,\n"
                        + "license_plate NVARCHAR(15) UNIQUE NOT NULL,\n"
                        + "vin NVARCHAR(20) UNIQUE NOT NULL,\n"
                        + "daily_rate DECIMAL(10, 2) NOT NULL,\n"
                        + "status NVARCHAR(20) NOT NULL CHECK (status IN ('available', 'rented', 'under maintenance')),\n"
                        + "location_id INT NOT NULL,\n"
                        + "FOREIGN KEY (location_id) REFERENCES Locations(location_id)\n"
                        + ")",

                "CREATE TABLE Bookings (\n"
                        + "booking_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "customer_id INT NOT NULL,\n"
                        + "vehicle_id INT NOT NULL,\n"
                        + "pickup_location_id INT NOT NULL,\n"
                        + "return_location_id INT NOT NULL,\n"
                        + "pickup_date DATETIME NOT NULL,\n"
                        + "return_date DATETIME NOT NULL,\n"
                        + "status NVARCHAR(20) NOT NULL CHECK (status IN ('active', 'completed', 'canceled')),\n"
                        + "FOREIGN KEY (customer_id) REFERENCES Customers(customer_id),\n"
                        + "FOREIGN KEY (vehicle_id) REFERENCES Vehicles(vehicle_id),\n"
                        + "FOREIGN KEY (pickup_location_id) REFERENCES Locations(location_id),\n"
                        + "FOREIGN KEY (return_location_id) REFERENCES Locations(location_id)\n"
                        + ")",

                "CREATE TABLE Payments (\n"
                        + "payment_id INT PRIMARY KEY IDENTITY(1,1),\n"
                        + "booking_id INT NOT NULL,\n"
                        + "payment_date DATETIME NOT NULL,\n"
                        + "amount DECIMAL(10, 2) NOT NULL,\n"
                        + "payment_method NVARCHAR(20) NOT NULL CHECK (payment_method IN ('credit card', 'cash', 'online payment')),\n"
                        + "payment_status NVARCHAR(20) NOT NULL CHECK (payment_status IN ('completed', 'pending', 'failed')),\n"
                        + "FOREIGN KEY (booking_id) REFERENCES Bookings(booking_id)\n"
                        + ")"
        };

        try (Connection connection = DriverManager.getConnection(connectionString);
             Statement statement = connection.createStatement()) {

            // Loop through each table and check if it exists
            for (int i = 0; i < tableNames.length; i++) {
                String tableName = tableNames[i];
                String checkTableSQL = "SELECT COUNT(*) AS table_count FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA = 'dbo' AND TABLE_NAME = '" + tableName + "'";

                // Check if the table exists
                ResultSet resultSet = statement.executeQuery(checkTableSQL);
                resultSet.next();
                int tableCount = resultSet.getInt("table_count");

                // If the table does not exist, create it
                if (tableCount == 0) {
                    statement.execute(createTableSQLs[i]);
                    System.out.println("Table '" + tableName + "' successfully created.");
                } else {
                    System.out.println("Table '" + tableName + "' already exists.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

}
