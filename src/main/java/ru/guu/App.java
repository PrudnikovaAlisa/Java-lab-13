package ru.guu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField field1 = new TextField();
        field1.setPromptText("Введите первое число");

        TextField field2 = new TextField();
        field2.setPromptText("Введите второе число");

        Button calcButton = new Button("Посчитать сумму");
        Label resultLabel = new Label("Сумма:");
        Button clearButton = new Button("Очистить");

        calcButton.setOnAction(event -> {
            String text1 = field1.getText().trim();
            String text2 = field2.getText().trim();

            if (text1.isEmpty() || text2.isEmpty()) {
                resultLabel.setText("Ошибка: заполните оба поля");
                return;
            }

            try {
                double num1 = Double.parseDouble(text1);
                double num2 = Double.parseDouble(text2);
                double sum = num1 + num2;
                resultLabel.setText("Сумма: " + sum);
            } catch (NumberFormatException e) {
                resultLabel.setText("Ошибка: введите корректные числа");
            }
        });

        clearButton.setOnAction(event -> {
            field1.clear();
            field2.clear();
            resultLabel.setText("Сумма:");
            field1.requestFocus();
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(field1, field2, calcButton, resultLabel, clearButton);

        Scene scene = new Scene(root, 400, 350);
        primaryStage.setTitle("Калькулятор суммы");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
