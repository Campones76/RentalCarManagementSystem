package io.github.campones76.rentalcarmanagementsystem.backend.DB;

import java.sql.*;

import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.DATABASE_NAME;
import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.connectionString;

public class CreateDB {
    public static void main(String[] args) {
        createDatabaseAndTablesIfNotExists();
    }

    public static void createDatabaseAndTablesIfNotExists() {
        createDatabase();
        createTables();
        insertInitialData();
    }

    public static void createDatabase() {
        try (Connection connection = DriverManager.getConnection(connectionString);
             Statement statement = connection.createStatement()) {
            // Check if the database already exists
            String checkIfDBExistsSQL = "SELECT COUNT(*) AS db_count FROM sys.databases WHERE name = '" + DATABASE_NAME + "'";
            ResultSet resultSet = statement.executeQuery(checkIfDBExistsSQL);
            resultSet.next();
            int dbCount = resultSet.getInt("db_count");

            if (dbCount == 0) {
                // Database doesn't exist, create it
                String createDatabaseSQL = "CREATE DATABASE " + DATABASE_NAME;
                statement.execute(createDatabaseSQL);
                System.out.println("New database created: " + DATABASE_NAME);
            } else {
                System.out.println("Using existing database: " + DATABASE_NAME);
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void createTables() {
        // SQL for creating tables
        String[] createTableSQLs = {
                "CREATE TABLE Customers ("
                        + "customer_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "first_name NVARCHAR(50) NOT NULL,"
                        + "last_name NVARCHAR(50) NOT NULL,"
                        + "email NVARCHAR(100) UNIQUE,"
                        + "phone NVARCHAR(15),"
                        + "address NVARCHAR(255),"
                        + "license_number NVARCHAR(20) UNIQUE,"
                        + "date_of_birth DATE"
                        + ")",

                "CREATE TABLE Categories ("
                        + "category_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "category_name NVARCHAR(50) NOT NULL UNIQUE,"
                        + "description NVARCHAR(255)"
                        + ")",

                "CREATE TABLE Locations ("
                        + "location_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "name NVARCHAR(100) NOT NULL,"
                        + "address NVARCHAR(255),"
                        + "phone NVARCHAR(15),"
                        + "operating_hours NVARCHAR(100)"
                        + ")",

                "CREATE TABLE Staff ("
                        + "staff_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "first_name NVARCHAR(50) NOT NULL,"
                        + "last_name NVARCHAR(50) NOT NULL,"
                        + "email NVARCHAR(100) UNIQUE,"
                        + "phone NVARCHAR(15),"
                        + "role NVARCHAR(20) NOT NULL,"
                        + "location_id INT NOT NULL,"
                        + "FOREIGN KEY (location_id) REFERENCES Locations(location_id)"
                        + ")",

                "CREATE TABLE Vehicles ("
                        + "vehicle_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "make NVARCHAR(50) NOT NULL,"
                        + "model NVARCHAR(50) NOT NULL,"
                        + "year INT,"
                        + "license_plate NVARCHAR(15) UNIQUE NOT NULL,"
                        + "vin NVARCHAR(20) UNIQUE NOT NULL,"
                        + "daily_rate DECIMAL(10, 2) NOT NULL,"
                        + "status NVARCHAR(20) NOT NULL CHECK (status IN ('available', 'rented', 'under maintenance', 'decommissioned')),"
                        + "location_id INT NOT NULL,"
                        + "category_id INT,"
                        + "FOREIGN KEY (location_id) REFERENCES Locations(location_id),"
                        + "FOREIGN KEY (category_id) REFERENCES Categories(category_id)"
                        + ")",

                "CREATE TABLE Bookings ("
                        + "booking_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "customer_id INT NOT NULL,"
                        + "vehicle_id INT NOT NULL,"
                        + "pickup_location_id INT NOT NULL,"
                        + "return_location_id INT NOT NULL,"
                        + "pickup_date DATETIME NOT NULL,"
                        + "return_date DATETIME NOT NULL,"
                        + "status NVARCHAR(20) NOT NULL CHECK (status IN ('active', 'completed', 'canceled')),"
                        + "FOREIGN KEY (customer_id) REFERENCES Customers(customer_id),"
                        + "FOREIGN KEY (vehicle_id) REFERENCES Vehicles(vehicle_id),"
                        + "FOREIGN KEY (pickup_location_id) REFERENCES Locations(location_id),"
                        + "FOREIGN KEY (return_location_id) REFERENCES Locations(location_id)"
                        + ")",

                "CREATE TABLE Payments ("
                        + "payment_id INT PRIMARY KEY IDENTITY(1,1),"
                        + "booking_id INT NOT NULL,"
                        + "payment_date DATETIME NOT NULL,"
                        + "amount DECIMAL(10, 2) NOT NULL,"
                        + "payment_method NVARCHAR(20) NOT NULL CHECK (payment_method IN ('credit card', 'cash', 'online payment')),"
                        + "payment_status NVARCHAR(20) NOT NULL CHECK (payment_status IN ('completed', 'pending', 'failed')),"
                        + "FOREIGN KEY (booking_id) REFERENCES Bookings(booking_id)"
                        + ")"
        };

        try (Connection connection = DriverManager.getConnection(connectionString);
             Statement statement = connection.createStatement()) {

            for (String sql : createTableSQLs) {
                statement.execute(sql);
                System.out.println("Table created successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Error creating tables: " + e.getMessage());
        }
    }

    public static void insertInitialData() {
        String insertCategoriesSQL = "INSERT INTO Categories (category_name, description) VALUES "
                + "('Sport', 'High-performance vehicles designed for speed and agility'),"
                + "('Luxury', 'High-end vehicles prioritizing comfort and premium features'),"
                + "('City', 'Compact and fuel-efficient vehicles ideal for urban environments'),"
                + "('SUV', 'Vehicles combining the features of a car and off-road vehicle'),"
                + "('Pickup', 'Vehicles designed with a flatbed for transporting goods or equipment'),"
                + "('Convertible', 'Cars with a retractable roof for open-air driving'),"
                + "('Electric', 'Vehicles powered entirely by electricity'),"
                + "('Van', 'Larger vehicles for transporting passengers or cargo'),"
                + "('Hatchback', 'Cars with a rear door that swings upward and offers versatile cargo space'),"
                + "('Crossover', 'A blend of sedan and SUV characteristics'),"
                + "('Sedan', 'Traditional cars with a separate trunk and designed for comfort'),"
                + "('Coupe', 'Two-door cars with a sporty design'),"
                + "('Off-road', 'Vehicles designed to handle rough off-road terrains'),"
                + "('Hybrid', 'Vehicles combining a traditional engine with an electric motor'),"
                + "('Family', 'Vehicles designed with space, safety, and comfort for families')";

        String insertLocationsSQL = "INSERT INTO Locations (name, address, phone, operating_hours) VALUES "
                + "('CarRentalGo Lisboa', 'Praça Afrânio Peixoto 13A, 1000-009 Lisboa', '+351218401176', 'Mon-Fri: 8:00 AM - 7:00 PM'),"
                + "('CarRentalGo Ponta Delgada', 'Rua Dr. Francisco Espinola de Mendonça 2 A, 9500-437 Ponta Delgada', '+351218401376', 'Mon-Fri: 8:00 AM - 7:00 PM'),"
                + "('CarRentalGo Angra do Heroísmo', 'Reguinho, 9700-110 Angra do Heroísmo', '+351218401476', 'Mon-Fri: 8:00 AM - 7:00 PM'),"
                + "('CarRentalGo Funchal', 'Edifício Sol, Rua da Casa Branca, R. do Bairro da Ajuda 33, 9000-113 Funchal', '+351218401576', 'Mon-Fri: 8:00 AM - 7:00 PM'),"
                + "('CarRentalGo Porto', 'R. de Santa Catarina 672, 4000-446 Porto', '+351218401676', 'Mon-Fri: 8:00 AM - 7:00 PM'),"
                + "('CarRentalGo Canedo', 'R. Portão do Maninho 219, 4525-521 Canedo', '+351218401776', 'Mon-Fri: 8:00 AM - 7:00 PM')";

        try (Connection connection = DriverManager.getConnection(connectionString);
             Statement statement = connection.createStatement()) {

            statement.execute(insertCategoriesSQL);
            System.out.println("Initial categories data inserted successfully.");

            statement.execute(insertLocationsSQL);
            System.out.println("Initial locations data inserted successfully.");

        } catch (SQLException e) {
            System.err.println("Error inserting initial data: " + e.getMessage());
        }
    }
}
