package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField txt_result; // Дэлгэц

    private double number1 = 0; // Эхний тоо
    private String operator = ""; // Үйлдлийн тэмдэг
    private boolean isStartNumber = true; // Шинэ тоо эхэлж байгааг хянах

    // C (Арилгах)
    @FXML
    void onClearClick(ActionEvent event) {
        txt_result.clear();
        number1 = 0;
        operator = "";
        isStartNumber = true;
    }

    // Тоонууд (0-9) болон цэг (.)
    @FXML
    void onNumberClick(ActionEvent event) {
        String number = ((Button) event.getSource()).getText();

        if (isStartNumber) {
            txt_result.setText(number);
            isStartNumber = false;
        } else {
            // Олон цэг (.) орохоос сэргийлнэ
            if (number.equals(".") && txt_result.getText().contains(".")) {
                return;
            }
            txt_result.appendText(number);
        }
    }

    // Үйлдлийн тэмдэгтүүд (+, -, *, /, %, ^) дарах үед
    @FXML
    void onOperatorClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (currentText.isEmpty() || currentText.equals("Алдаа")) {
            return;
        }

        String btnText = ((Button) event.getSource()).getText();

        // Нэг тооны үйлдлүүд — шууд бодно
        switch (btnText) {
            case "√":
                double sqrtVal = Double.parseDouble(currentText);
                if (sqrtVal < 0) { txt_result.setText("Алдаа"); return; }
                txt_result.setText(formatResult(Math.sqrt(sqrtVal)));
                isStartNumber = true;
                return;

            case "x²": // Зэрэг дэвшүүлэх (Квадрат)
                double sqVal = Double.parseDouble(currentText);
                txt_result.setText(formatResult(Math.pow(sqVal, 2)));
                isStartNumber = true;
                return;

            case "n!":
                int factVal = (int) Double.parseDouble(currentText);
                if (factVal < 0 || factVal > 20) { txt_result.setText("Алдаа"); return; }
                txt_result.setText(formatResult(factorial(factVal)));
                isStartNumber = true;
                return;
        }

        // Хоёр тооны үйлдлүүд — operator хадгалж дараагийн тоог хүлээнэ
        number1 = Double.parseDouble(currentText);
        operator = btnText;
        isStartNumber = true;
    }

    // Факториал тооцоолох туслах функц
    private long factorial(int n) {
        if (n == 0 || n == 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Үр дүнг цэвэрхэн харуулах туслах функц
    private String formatResult(double value) {
        if (Double.isInfinite(value) || Double.isNaN(value)) return "Алдаа";
        if (value == (long) value) return String.valueOf((long) value);
        return String.valueOf(value);
    }

    // Тэнцүү (=) дарах үед (Алдаа засав)
    @FXML
    void onEqualClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (operator.isEmpty() || currentText.isEmpty() || currentText.equals("Алдаа")) {
            return;
        }

        double number2 = Double.parseDouble(currentText);
        double result = 0;

        switch (operator) {
            case "+":
                result = number1 + number2;
                break;
            case "-":
                result = number1 - number2;
                break;
            case "*":
                result = number1 * number2;
                break;
            case "/":
                if (number2 == 0) {
                    txt_result.setText("Алдаа");
                    operator = "";
                    isStartNumber = true;
                    return;
                }
                result = number1 / number2;
                break;
            case "%": // ЗАСВАР: % үйлдлийг нэмж өгөв
                if (number2 == 0) {
                    txt_result.setText("Алдаа");
                    operator = "";
                    isStartNumber = true;
                    return;
                }
                result = number1 % number2;
                break;
            case "^": // ЗАСВАР: Зэрэг дэвшүүлэх (x^y) логикийг нэмэв
                result = Math.pow(number1, number2);
                break;
        }

        txt_result.setText(formatResult(result));
        operator = "";
        isStartNumber = true;
    }

    // Тэмдэг солих (+/-)
    @FXML
    void onPlusMinusClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (currentText.isEmpty() || currentText.equals("0") || currentText.equals("Алдаа")) {
            return;
        }

        double value = Double.parseDouble(currentText);
        value = value * -1; // Тэмдгийг солих
        txt_result.setText(formatResult(value));
    }
}