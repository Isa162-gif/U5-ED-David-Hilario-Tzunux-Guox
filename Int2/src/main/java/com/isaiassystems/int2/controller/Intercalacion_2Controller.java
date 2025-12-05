package com.isaiassystems.int2.controller;


import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class Intercalacion_2Controller {

    @FXML
    private TextArea listA;

    @FXML
    private TextArea listB;

    @FXML
    private TextArea resultArea;

    // EN: Called when user clicks the button
    // ES: Se ejecuta al presionar el botón
    @FXML
    protected void onIntercalate() {

        String[] a = parseList(listA.getText());
        String[] b = parseList(listB.getText());

        String[] result = intercalate(a, b);

        resultArea.setText(arrayToString(result));
    }

    /* ========== Parse Lists ========== */
    private String[] parseList(String text) {

        String[] parts = text.split(",");

        // Trim spaces
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }

        return parts;
    }

    /* ========== Intercalation for Strings ========== */
    private String[] intercalate(String[] a, String[] b) {

        String[] result = new String[a.length + b.length];
        int i = 0, j = 0, k = 0;

        // EN: Merge alphabetically
        // ES: Mezclar alfabéticamente
        while (i < a.length && j < b.length) {

            // compareToIgnoreCase → alphabetical order
            if (a[i].compareToIgnoreCase(b[j]) <= 0) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        // Remaining elements
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }

    private String arrayToString(String[] arr) {

        StringBuilder sb = new StringBuilder();
        for (String s : arr) sb.append(s).append("\n");

        return sb.toString();
    }
}
