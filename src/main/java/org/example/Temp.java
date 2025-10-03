package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Temp extends Application {

    private TextField inputField = new TextField();
    private Label resultLabel = new Label();
    private double inputValue;
    private double outputValue;
    private String lastConversionType = "";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        inputField.setPromptText("Enter temperature");

        Button cToFButton = new Button("Celsius to Fahrenheit");
        cToFButton.setOnAction(e -> {
            try {
                inputValue = Double.parseDouble(inputField.getText());
                outputValue = (inputValue * 9 / 5) + 32;
                resultLabel.setText(String.format("Fahrenheit: %.2f", outputValue));
                lastConversionType = "C_TO_F";
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        Button fToCButton = new Button("Fahrenheit to Celsius");
        fToCButton.setOnAction(e -> {
            try {
                inputValue = Double.parseDouble(inputField.getText());
                outputValue = (inputValue - 32) * 5 / 9;
                resultLabel.setText(String.format("Celsius: %.2f", outputValue));
                lastConversionType = "F_TO_C";
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        Button kToCButton = new Button("Kelvin to Celsius");
        kToCButton.setOnAction(e -> {
            try {
                inputValue = Double.parseDouble(inputField.getText());
                outputValue = inputValue - 273.15;
                resultLabel.setText(String.format("Celsius: %.2f", outputValue));
                lastConversionType = "K_TO_C";
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        Button cToKButton = new Button("Celsius to Kelvin");
        cToKButton.setOnAction(e -> {
            try {
                inputValue = Double.parseDouble(inputField.getText());
                outputValue = inputValue + 273.15;
                resultLabel.setText(String.format("Kelvin: %.2f", outputValue));
                lastConversionType = "C_TO_K";
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        Button saveButton = new Button("Save to DB");
        saveButton.setOnAction(e -> {
            if (lastConversionType.isEmpty()) {
                resultLabel.setText("No conversion to save!");
                return;
            }
            Database.saveTemperature(inputValue, outputValue, lastConversionType, resultLabel);
        });

        VBox root = new VBox(10, inputField, cToFButton, fToCButton, kToCButton, cToKButton, resultLabel, saveButton);
        Scene scene = new Scene(root, 350, 300);

        stage.setTitle("Temperature Converter");
        stage.setScene(scene);
        stage.show();
    }
}