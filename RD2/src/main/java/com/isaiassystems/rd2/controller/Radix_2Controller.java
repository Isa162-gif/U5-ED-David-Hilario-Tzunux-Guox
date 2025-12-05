package com.isaiassystems.rd2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Radix_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    protected void onSort() {

        String text = inputArea.getText();
        String[] parts = text.split(",");

        int[] years = new int[parts.length];

        // EN: Convert to integers (years)
        // ES: Convertir a enteros (años)
        for (int i = 0; i < parts.length; i++) {
            years[i] = Integer.parseInt(parts[i].trim());
        }

        radixSort(years);

        // EN: Build output string
        // ES: Construir cadena de salida
        StringBuilder sb = new StringBuilder();
        for (int y : years) sb.append(y).append(" ");

        outputArea.setText(sb.toString());
    }

    /* ========== Radix Sort ========== */

    private void radixSort(int[] arr) {

        int max = getMax(arr);

        // EN: Process digits
        // ES: Procesar dígitos
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    private int getMax(int[] arr) {

        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        return max;
    }

    private void countingSort(int[] arr, int exp) {

        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        // Count occurrences
        for (int value : arr) {
            int index = (value / exp) % 10;
            count[index]++;
        }

        // Accumulate positions
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build output
        for (int i = n - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }
}
