package com.project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField display;

    private double firstOperand = 0;
    private String operator = "";
    private boolean startNewNumber = true; // true = el siguiente dígito empieza un número nuevo

    // Se llama al pulsar 0-9
    @FXML
    private void actionDigit(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();

        if (startNewNumber || display.getText().equals("0")) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            display.appendText(digit);
        }
    }

    // Se llama al pulsar "."
    @FXML
    private void actionDecimal(ActionEvent event) {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.appendText(".");
        }
    }

    // Se llama al pulsar + - * /
    @FXML
    private void actionOperator(ActionEvent event) {
        // Si ya había una operación pendiente y se ha escrito un segundo número, la resolvemos (encadenado: 2+3+4)
        if (!operator.isEmpty() && !startNewNumber) {
            calculate();
        }
        firstOperand = readDisplay();
        operator = ((Button) event.getSource()).getText();
        startNewNumber = true;
    }

    // Se llama al pulsar "="
    @FXML
    private void actionEquals(ActionEvent event) {
        if (operator.isEmpty()) return;
        calculate();
        operator = "";
        startNewNumber = true;
    }

    // Se llama al pulsar "C"
    @FXML
    private void actionClear(ActionEvent event) {
        display.setText("0");
        firstOperand = 0;
        operator = "";
        startNewNumber = true;
    }

    // Realiza la operación pendiente y muestra el resultado
    private void calculate() {
        double second = readDisplay();
        double result = 0;

        switch (operator) {
            case "+": result = firstOperand + second; break;
            case "-": result = firstOperand - second; break;
            case "*": result = firstOperand * second; break;
            case "/":
                if (second == 0) {
                    display.setText("Error");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                result = firstOperand / second;
                break;
        }

        display.setText(format(result));
        firstOperand = result;
    }

    private double readDisplay() {
        try {
            return Double.parseDouble(display.getText());
        } catch (NumberFormatException e) {
            return 0; // por si la pantalla muestra "Error"
        }
    }

    // Quita el ".0" si el resultado es entero
    private String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}