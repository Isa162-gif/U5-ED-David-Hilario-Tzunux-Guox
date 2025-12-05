package com.isaiassystems.mezd3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class MezclaDirecta_3Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea logArea;

    @FXML
    private TextArea resultArea;

    private int divisionCount;

    @FXML
    protected void onAnalyze() {

        divisionCount = 0;
        logArea.clear();

        String[] parts = inputArea.getText().split(",");
        int[] numbers = new int[parts.length];

        // EN: Convert input to integers
        // ES: Convertir entrada a enteros
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        mergeSort(numbers, 0, numbers.length - 1);

        logArea.appendText("\nTotal divisions: " + divisionCount);

        resultArea.setText(arrayToString(numbers));
    }

    /* =================== MERGE SORT WITH DIVISION LOG =================== */

    private void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            divisionCount++;
            logArea.appendText("Division " + divisionCount +
                    ": [" + left + " , " + right + "]\n");

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
