package com.isaiassystems.bj3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Random;

public class Burbuja_3Controller {

    @FXML
    private TextArea originalArea;

    @FXML
    private TextArea sortedArea;

    // EN: Runs when user clicks the button
    // ES: Se ejecuta cuando el usuario presiona el botón
    @FXML
    protected void onSort() {

        int[] numbers = new int[10];
        Random rand = new Random();

        // EN: Generate random numbers
        // ES: Generar números aleatorios
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100) + 1; // 1 a 100
        }

        // EN: Show original numbers
        // ES: Mostrar números originales
        originalArea.setText(arrayToString(numbers));

        // EN: Sort using Bubble Sort
        // ES: Ordenar usando Burbuja
        bubbleSort(numbers);

        // EN: Show sorted numbers
        // ES: Mostrar números ordenados
        sortedArea.setText(arrayToString(numbers));
    }

    // EN: Bubble Sort algorithm
    // ES: Algoritmo Burbuja
    private void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {

            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    // EN: Swap elements
                    // ES: Intercambiar elementos
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) break; // EN: Stop when already sorted
            // ES: Detener cuando ya está ordenado
        }
    }

    // EN: Converts int array to a printable String
    // ES: Convierte arreglo a texto imprimible
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
