package com.isaiassystems.q2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Quicksort_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Runs when user clicks the sort button
    // ES: Se ejecuta al presionar el botón ordenar
    @FXML
    protected void onSort() {
        String text = inputArea.getText();

        // EN: Split words by comma
        // ES: Separar palabras por coma
        String[] words = text.split(",");

        // EN: Trim spaces
        // ES: Quitar espacios
        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].trim();
        }

        quicksort(words, 0, words.length - 1);

        // EN: Build output text
        // ES: Construir texto de salida
        StringBuilder sb = new StringBuilder();
        for (String w : words) sb.append(w).append("\n");

        outputArea.setText(sb.toString());
    }

    // EN: Quicksort for Strings
    // ES: Quicksort para Strings
    private void quicksort(String[] arr, int low, int high) {
        if (low < high) {

            int pi = partition(arr, low, high);

            quicksort(arr, low, pi - 1);
            quicksort(arr, pi + 1, high);
        }
    }

    // EN: Partition compares alphabetically ignoring case
    // ES: Partición compara alfabéticamente ignorando mayúsculas
    private int partition(String[] arr, int low, int high) {

        String pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j].compareToIgnoreCase(pivot) <= 0) {

                i++;

                // swap
                String temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        String temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
