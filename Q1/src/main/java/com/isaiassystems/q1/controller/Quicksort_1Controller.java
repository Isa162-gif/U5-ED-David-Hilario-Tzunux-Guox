package com.isaiassystems.q1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Quicksort_1Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Triggered when user clicks "Sort"
    // ES: Ejecutado cuando el usuario presiona "Ordenar"
    @FXML
    protected void onSort() {
        String text = inputArea.getText();

        // EN: Split values by comma
        // ES: Separar valores por coma
        String[] parts = text.split(",");

        int[] numbers = new int[parts.length];

        // EN: Convert to integers
        // ES: Convertir a enteros
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        quicksort(numbers, 0, numbers.length - 1);

        // EN: Build output string
        // ES: Construir texto de salida
        StringBuilder sb = new StringBuilder();
        for (int n : numbers) sb.append(n).append(" ");

        outputArea.setText(sb.toString());
    }

    // EN: Quicksort recursive method
    // ES: Método recursivo Quicksort
    private void quicksort(int[] arr, int low, int high) {
        if (low < high) {

            int pi = partition(arr, low, high);

            // EN: Sort left side
            // ES: Ordenar lado izquierdo
            quicksort(arr, low, pi - 1);

            // EN: Sort right side
            // ES: Ordenar lado derecho
            quicksort(arr, pi + 1, high);
        }
    }

    // EN: Partition using last element as pivot
    // ES: Partición usando el último elemento como pivote
    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high];  // pivote
        int i = low - 1;        // índice del menor

        for (int j = low; j < high; j++) {

            // EN: If current element <= pivot
            // ES: Si el elemento actual <= pivote
            if (arr[j] <= pivot) {

                i++;

                // EN: Swap
                // ES: Intercambiar
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // EN: Place pivot in correct position
        // ES: Colocar pivote en posición correcta
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
