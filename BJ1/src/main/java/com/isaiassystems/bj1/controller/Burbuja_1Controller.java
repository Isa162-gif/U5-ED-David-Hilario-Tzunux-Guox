package com.isaiassystems.bj1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Burbuja_1Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    protected void onSort() {
        String text = inputArea.getText();
        String[] parts = text.split(",");

        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        bubbleSort(numbers);

        StringBuilder sb = new StringBuilder();
        for (int n : numbers) sb.append(n).append(" ");
        outputArea.setText(sb.toString());
    }

    private void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {

            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;  // ← CORREGIDO
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }
}
