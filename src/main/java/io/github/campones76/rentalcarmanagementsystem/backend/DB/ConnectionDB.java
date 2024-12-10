package io.github.campones76.rentalcarmanagementsystem.backend.DB;

public class ConnectionDB {
    //static String SERVER_NAME = "192.168.1.70";
    static String SERVER_NAME = "10.103.100.24";
    static String DATABASE_NAME = "CarRentalGo";
    static String UID = "crg";
    static String PWD = "VeryStr0ngP@ssw0rd";

    public static String connectionString = String.format("jdbc:sqlserver://%s;databaseName=%s;user=%s;password=%s;trustServerCertificate=true", SERVER_NAME, DATABASE_NAME, UID, PWD);
}
