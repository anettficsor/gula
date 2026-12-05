/*
 * File: MainController.java
 * Author: Ficsor Anett
 * Copyright: 2026, Ficsor Anett
 * Group: szoftE2
 * Date: 2026-12-05
 * Github: https://github.com/anettficsor/gula
 * Licenc: MIT
 */



package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField baseField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField resultField;


       @FXML
    private void initialize() {
        resultField.setEditable(false);
    }


    @FXML
    void onCalculate(ActionEvent event) {
         try {
            double a = Double.parseDouble(baseField.getText().trim().replace(',', '.'));
            double h = Double.parseDouble(heightField.getText().trim().replace(',', '.'));

            if (a <= 0 || h <= 0) {
                resultField.setText("Pozitív számot adj meg!");
                return;
            }

            double terfogat = 1.0 / 3 * a * a * h;
            resultField.setText(String.format("%.2f", terfogat));
        } catch (NumberFormatException e) {
            resultField.setText("Hibás adat!");
        }

    }

    @FXML
    void onReset(ActionEvent event) {
        baseField.clear();
        heightField.clear();
        resultField.clear();
        baseField.requestFocus();

    }

}










 



 
  
