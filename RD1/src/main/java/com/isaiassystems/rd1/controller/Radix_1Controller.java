package com.isaiassystems.rd1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Radix_1Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    protected void onSort() {

        String text = inputArea.getText();
        String[] parts = text.split(",");

        int[] numbers = new int[parts.length];

        // EN: Convert input to integers
        // ES: Convertir entrada a enteros
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        radixSort(numbers);

        // EN: Build output
        // ES: Construir salida
        StringBuilder sb = new StringBuilder();
        for (int n : numbers) sb.append(n).append(" ");

        outputArea.setText(sb.toString());
    }

    // EN: Main Radix Sort
    // ES: Radix Sort principal
    private void radixSort(int[] arr) {

        int max = getMax(arr);

        // EN: Process digits from least significant to most significant
        // ES: Procesar dígitos desde el menos significativo al más significativo
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    // EN: Get maximum value in array
    // ES: Obtener valor máximo del arreglo
    private int getMax(int[] arr) {
        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        return max;
    }

    // EN: Counting sort used in each digit pass
    // ES: Counting sort usado en cada pasada del dígito
    private void countingSort(int[] arr, int exp) {

        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        // Count digits
        for (int value : arr) {
            int index = (value / exp) % 10;
            count[index]++;
        }

        // Accumulate count
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build output array
        for (int i = n - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        // Copy to original
        System.arraycopy(output, 0, arr, 0, n);
    }
}
