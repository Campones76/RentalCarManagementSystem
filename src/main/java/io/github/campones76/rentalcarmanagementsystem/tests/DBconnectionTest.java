package io.github.campones76.rentalcarmanagementsystem.tests;

import java.sql.*;

import static io.github.campones76.rentalcarmanagementsystem.backend.DB.ConnectionDB.connectionString;
import static io.github.campones76.rentalcarmanagementsystem.backend.DB.OperationsDB.closeResources;

public class DBconnectionTest {
    public static void main(String[] args) {

        try{
            Connection connection = DriverManager.getConnection(connectionString);

            System.out.println("Connected to database successfully! :D");

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("select * from Customers");

            while ( resultSet.next() ) {
                System.out.println(resultSet.getString("customer_id"));
            }
            /*resultSet.close();
            statement.close();
            connection.close();*/
            closeResources(connection, statement, resultSet);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}
