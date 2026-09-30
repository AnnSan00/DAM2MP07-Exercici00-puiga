package com.project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class Controller {

    @FXML
    private TextField inputNum1;

    @FXML
    private TextField inputNum2;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnSub;

    @FXML
    private Button btnMul;

    @FXML
    private Button btnDiv;

    @FXML
    private Text textResult;

    // Función auxiliar para leer los números de los TextField
    private double[] getInputs() throws NumberFormatException {
        double num1 = Double.parseDouble(inputNum1.getText().replace(',', '.'));
        double num2 = Double.parseDouble(inputNum2.getText().replace(',', '.'));
        return new double[]{num1, num2};
    }

    @FXML
    private void actionAdd(ActionEvent event) {
        try {
            double[] nums = getInputs();
            double res = nums[0] + nums[1];
            textResult.setText("Resultado: " + res);
        } catch (NumberFormatException e) {
            textResult.setText("Error: Ingresa números válidos");
        }
    }

    @FXML
    private void actionSub(ActionEvent event) {
        try {
            double[] nums = getInputs();
            double res = nums[0] - nums[1];
            textResult.setText("Resultado: " + res);
        } catch (NumberFormatException e) {
            textResult.setText("Error: Ingresa números válidos");
        }
    }

    @FXML
    private void actionMul(ActionEvent event) {
        try {
            double[] nums = getInputs();
            double res = nums[0] * nums[1];
            textResult.setText("Resultado: " + res);
        } catch (NumberFormatException e) {
            textResult.setText("Error: Ingresa números válidos");
        }
    }

    @FXML
    private void actionDiv(ActionEvent event) {
        try {
            double[] nums = getInputs();
            if (nums[1] == 0) {
                textResult.setText("Error: División por 0");
            } else {
                double res = nums[0] / nums[1];
                textResult.setText("Resultado: " + res);
            }
        } catch (NumberFormatException e) {
            textResult.setText("Error: Ingresa números válidos");
        }
    }
}