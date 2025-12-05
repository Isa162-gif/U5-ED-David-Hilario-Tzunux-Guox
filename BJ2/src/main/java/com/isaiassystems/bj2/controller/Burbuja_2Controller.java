package com.isaiassystems.bj2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Burbuja_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Executes when user clicks the Sort button
    // ES: Se ejecuta cuando el usuario presiona el botón Ordenar
    @FXML
    protected void onSort() {

        // EN: Read input text
        // ES: Leer texto de entrada
        String text = inputArea.getText();

        // EN: Split names by comma
        // ES: Dividir nombres por coma
        String[] names = text.split(",");

        // EN: Trim spaces
        // ES: Quitar espacios
        for (int i = 0; i < names.length; i++) {
            names[i] = names[i].trim();
        }

        bubbleSortNames(names); // Ordenar nombres

        // EN: Build output
        // ES: Construir salida
        StringBuilder sb = new StringBuilder();
        for (String s : names) sb.append(s).append("\n");

        outputArea.setText(sb.toString());
    }

    // EN: Bubble sort adapted for Strings
    // ES: Método Burbuja adaptado para Strings
    private void bubbleSortNames(String[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {

            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                // EN: Compare ignoring case
                // ES: Comparar ignorando mayúsculas
                if (arr[j].compareToIgnoreCase(arr[j + 1]) > 0) {

                    // EN: Swap strings
                    // ES: Intercambiar cadenas
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) break; // Optimización
        }
    }
}
