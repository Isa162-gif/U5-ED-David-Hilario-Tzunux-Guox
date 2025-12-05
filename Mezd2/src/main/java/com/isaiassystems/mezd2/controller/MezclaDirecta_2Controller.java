package com.isaiassystems.mezd2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class MezclaDirecta_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    // EN: Called when user clicks SORT
    // ES: Se ejecuta cuando el usuario presiona ORDENAR
    @FXML
    protected void onSort() {

        String[] parts = inputArea.getText().split(",");
        int[] numbers = new int[parts.length];

        // EN: Convert to integers
        // ES: Convertir texto a enteros
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        mergeSort(numbers, 0, numbers.length - 1);

        // EN: Build sorted output
        // ES: Construir salida ordenada
        StringBuilder sb = new StringBuilder();
        for (int n : numbers) sb.append(n).append(" ");

        outputArea.setText(sb.toString());
    }


    /* =================== MERGE SORT =================== */

    private void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            // EN: Sort left half
            // ES: Ordenar mitad izquierda
            mergeSort(arr, left, mid);

            // EN: Sort right half
            // ES: Ordenar mitad derecha
            mergeSort(arr, mid + 1, right);

            // EN: Merge halves
            // ES: Mezclar mitades
            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0;
        int k = left;

        // EN: Merge sorted subarrays
        // ES: Mezclar subarreglos ordenados
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        // Copy remaining elements
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}
