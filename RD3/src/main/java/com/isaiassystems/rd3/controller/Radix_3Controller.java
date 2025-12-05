package com.isaiassystems.rd3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Random;

public class Radix_3Controller {

    @FXML
    private TextArea originalArea;

    @FXML
    private TextArea sortedArea;

    @FXML
    private TextArea passesArea;

    @FXML
    protected void onSort() {

        int[] numbers = new int[15];
        Random rand = new Random();

        // EN: Generate 15 random numbers
        // ES: Generar 15 números aleatorios
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(500) + 1;
        }

        originalArea.setText(arrayToString(numbers));

        passesArea.clear();

        radixSort(numbers);

        sortedArea.setText(arrayToString(numbers));
    }

    /* ================= Radix Sort ================= */

    private void radixSort(int[] arr) {

        int max = getMax(arr);

        // EN: Each iteration processes a digit
        // ES: Cada iteración procesa un dígito
        for (int exp = 1; max / exp > 0; exp *= 10) {

            countingSort(arr, exp);

            passesArea.appendText("After exp=" + exp + ": " + arrayToString(arr) + "\n");
        }
    }

    private int getMax(int[] arr) {
        int max = arr[0];
        for (int n : arr) if (n > max) max = n;
        return max;
    }

    private void countingSort(int[] arr, int exp) {

        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int value : arr) {
            int index = (value / exp) % 10;
            count[index]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}

