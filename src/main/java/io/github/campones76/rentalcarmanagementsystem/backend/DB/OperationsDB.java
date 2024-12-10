package io.github.campones76.rentalcarmanagementsystem.backend.DB;

import java.sql.*;

public class OperationsDB {

    // Function to close resources
    public static void closeResources(Connection connection, Statement statement, ResultSet resultSet) {
        try {
            if (resultSet != null) {
                resultSet.close();
                System.out.println("Closed ResultSet");
            }
            if (statement != null) {
                statement.close();
                System.out.println("Closed PreparedStatement");
            }
            if (connection != null) {
                connection.close();
                System.out.println("Closed Connection");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //
}
