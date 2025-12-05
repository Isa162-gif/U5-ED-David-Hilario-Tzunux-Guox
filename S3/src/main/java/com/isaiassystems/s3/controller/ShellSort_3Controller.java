package com.isaiassystems.s3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Random;

public class ShellSort_3Controller {

    @FXML
    private TextArea originalArea;

    @FXML
    private TextArea shellArea;

    @FXML
    private TextArea bubbleArea;

    @FXML
    private TextArea timeArea;

    @FXML
    protected void onSort() {

        int[] numbers = new int[20];
        Random rand = new Random();

        // EN: Generate random numbers
        // ES: Generar números aleatorios
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(500) + 1;
        }

        originalArea.setText(arrayToString(numbers));

        // EN: Copy array for both algorithms
        // ES: Copiar arreglo para ambos algoritmos
        int[] shellCopy = numbers.clone();
        int[] bubbleCopy = numbers.clone();

        /* SHELLSORT */
        long startShell = System.nanoTime();
        shellSort(shellCopy);
        long endShell = System.nanoTime();

        shellArea.setText(arrayToString(shellCopy));

        /* BUBBLE SORT */
        long startBubble = System.nanoTime();
        bubbleSort(bubbleCopy);
        long endBubble = System.nanoTime();

        bubbleArea.setText(arrayToString(bubbleCopy));

        // EN: Show time results
        // ES: Mostrar tiempos
        timeArea.setText(
                "ShellSort: " + ((endShell - startShell) / 1_000_000.0) + " ms\n" +
                        "BubbleSort: " + ((endBubble - startBubble) / 1_000_000.0) + " ms"
        );
    }

    /* ============ ShellSort Algorithm ============ */
    private void shellSort(int[] arr) {

        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                int temp = arr[i];
                int j;

                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }

                arr[j] = temp;
            }
        }
    }

    /* ============ Bubble Sort Algorithm ============ */
    private void bubbleSort(int[] arr) {

        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {

            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
