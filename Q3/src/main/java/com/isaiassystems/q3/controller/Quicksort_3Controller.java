package com.isaiassystems.q3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Random;

public class Quicksort_3Controller {

    @FXML
    private TextArea originalArea;

    @FXML
    private TextArea sortedArea;

    @FXML
    private TextArea pivotArea;

    @FXML
    protected void onSort() {

        int[] numbers = new int[10];
        Random rand = new Random();

        // EN: Generate random numbers
        // ES: Generar números aleatorios
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100) + 1;
        }

        // EN: Show original array
        // ES: Mostrar arreglo original
        originalArea.setText(arrayToString(numbers));

        pivotArea.clear(); // limpiar pivotes

        quicksort(numbers, 0, numbers.length - 1);

        // EN: Show sorted array
        // ES: Mostrar arreglo ordenado
        sortedArea.setText(arrayToString(numbers));
    }

    private void quicksort(int[] arr, int low, int high) {
        if (low < high) {

            int pi = partition(arr, low, high);

            quicksort(arr, low, pi - 1);
            quicksort(arr, pi + 1, high);
        }
    }

    // EN: Partition with pivot recording
    // ES: Partición con registro de pivotes
    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        pivotArea.appendText("Pivot: " + pivot + "\n");

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {

                i++;

                // swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
