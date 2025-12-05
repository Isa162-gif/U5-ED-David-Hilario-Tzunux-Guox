package com.isaiassystems.s1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class ShellSort_1Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Triggered when Sort button is pressed
    // ES: Se ejecuta cuando se presiona el botón Ordenar
    @FXML
    protected void onSort() {

        String text = inputArea.getText();

        // EN: Split by commas
        // ES: Separar por comas
        String[] parts = text.split(",");

        int[] numbers = new int[parts.length];

        // EN: Convert text to integers
        // ES: Convertir texto a enteros
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        shellSort(numbers);

        // EN: Build result string
        // ES: Construir texto resultado
        StringBuilder sb = new StringBuilder();
        for (int n : numbers) sb.append(n).append(" ");

        outputArea.setText(sb.toString());
    }

    // EN: ShellSort algorithm
    // ES: Algoritmo ShellSort
    private void shellSort(int[] arr) {

        int n = arr.length;

        // EN: Start with gap = n/2
        // ES: Iniciar con salto n/2
        for (int gap = n / 2; gap > 0; gap /= 2) {

            // EN: Gap-based insertion sort
            // ES: Inserción basada en saltos
            for (int i = gap; i < n; i++) {

                int temp = arr[i];
                int j;

                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }

                arr[j] = temp;
            }
        }
    }
}
