package com.isaiassystems.s2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class ShellSort_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Executes when Sort button is pressed
    // ES: Se ejecuta cuando se presiona el botón Ordenar
    @FXML
    protected void onSort() {

        String text = inputArea.getText();

        // EN: Split by comma
        // ES: Dividir por coma
        String[] parts = text.split(",");

        double[] values = new double[parts.length];

        // EN: Convert input strings to doubles
        // ES: Convertir cadenas a valores double
        for (int i = 0; i < parts.length; i++) {
            values[i] = Double.parseDouble(parts[i].trim());
        }

        shellSort(values);

        // EN: Build result message
        // ES: Construir mensaje de resultado
        StringBuilder sb = new StringBuilder();
        for (double d : values) sb.append(d).append(" ");

        outputArea.setText(sb.toString());
    }

    // EN: ShellSort algorithm adapted for doubles
    // ES: Algoritmo ShellSort adaptado a doubles
    private void shellSort(double[] arr) {

        int n = arr.length;

        // EN: Starting with gap = n/2
        // ES: Comenzar con salto = n/2
        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                double temp = arr[i];
                int j;

                // EN: Gap-based insertion sort
                // ES: Inserción basada en saltos
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }

                arr[j] = temp;
            }
        }
    }
}
