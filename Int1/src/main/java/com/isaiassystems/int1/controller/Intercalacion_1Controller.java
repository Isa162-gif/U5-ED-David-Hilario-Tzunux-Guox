package com.isaiassystems.int1.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Intercalacion_1Controller {

    @FXML
    private TextArea listA;

    @FXML
    private TextArea listB;

    @FXML
    private TextArea resultArea;

    // EN: Executes when user clicks the button
    // ES: Se ejecuta cuando el usuario presiona el botón
    @FXML
    protected void onIntercalate() {

        int[] a = parseList(listA.getText());
        int[] b = parseList(listB.getText());

        int[] result = intercalate(a, b);

        resultArea.setText(arrayToString(result));
    }

    /* ========== Parse Input Lists ========== */
    private int[] parseList(String text) {
        String[] parts = text.split(",");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }

        return arr;
    }

    /* ========== Intercalación ========== */
    private int[] intercalate(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        // EN: Merge while both lists have elements
        // ES: Mezclar mientras ambas listas tengan elementos
        while (i < a.length && j < b.length) {

            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        // EN: Copy remaining elements
        // ES: Copiar elementos restantes
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }

    /* ========== Convert array to text ========== */
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
