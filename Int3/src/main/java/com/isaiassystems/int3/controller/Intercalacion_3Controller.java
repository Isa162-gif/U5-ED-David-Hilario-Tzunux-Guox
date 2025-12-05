package com.isaiassystems.int3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Arrays;
import java.util.Random;

public class Intercalacion_3Controller {

    @FXML
    private TextArea originalA;

    @FXML
    private TextArea originalB;

    @FXML
    private TextArea sortedA;

    @FXML
    private TextArea sortedB;

    @FXML
    private TextArea resultArea;

    @FXML
    protected void onGenerate() {

        Random rand = new Random();

        int[] A = new int[10];
        int[] B = new int[10];

        // EN: Generate random values
        // ES: Generar valores aleatorios
        for (int i = 0; i < 10; i++) {
            A[i] = rand.nextInt(100) + 1;
            B[i] = rand.nextInt(100) + 1;
        }

        originalA.setText(arrayToString(A));
        originalB.setText(arrayToString(B));

        // EN: Sort both arrays
        // ES: Ordenar ambos arreglos
        Arrays.sort(A);
        Arrays.sort(B);

        sortedA.setText(arrayToString(A));
        sortedB.setText(arrayToString(B));

        // EN: Intercalate sorted arrays
        // ES: Intercalar arreglos ordenados
        int[] result = intercalate(A, B);

        resultArea.setText(arrayToString(result));
    }

    /* ========== Intercalación ========== */
    private int[] intercalate(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        // EN: Merge while both arrays have data
        // ES: Mezclar mientras ambos arreglos tengan datos
        while (i < a.length && j < b.length) {

            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }

    /* ========== Utility method ========== */
    private String arrayToString(int[] arr) {

        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
