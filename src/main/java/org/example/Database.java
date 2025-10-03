package org.example;


import java.sql.*;
import javafx.scene.control.Label;

public class Database {
    private static final String URL = "jdbc:mariadb://host.docker.internal:3306/week7_assignment";

    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static void saveTemperature(double input, double output, String conversionType, Label statusLabel) {
        String sql = "INSERT INTO temperature_log (celsius, fahrenheit, kelvin, conversion_type) VALUES (?, ?, ?, ?)";



        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            double celsius = 0, fahrenheit = 0, kelvin = 0;

            switch (conversionType) {
                case "C_TO_F":
                    celsius = input;
                    fahrenheit = output;
                    break;
                case "F_TO_C":
                    fahrenheit = input;
                    celsius = output;
                    break;
                case "C_TO_K":
                    celsius = input;
                    kelvin = output;
                    break;
                case "K_TO_C":
                    kelvin = input;
                    celsius = output;
                    break;
            }

            stmt.setDouble(1, celsius);
            stmt.setDouble(2, fahrenheit);
            stmt.setDouble(3, kelvin);
            stmt.setString(4, conversionType);
            stmt.executeUpdate();
            statusLabel.setText("Saved to database!");

        } catch (SQLException e) {
            statusLabel.setText("DB Error: " + e.getMessage());
        }
    }


}