package com.isaiassystems.mezd.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Arrays;

public class MezclaDirecta_1Controller {

    @FXML
    private TextArea inputArea, halfA, halfB, resultArea;

    @FXML
    protected void onProcess() {

        String[] parts = inputArea.getText().split(",");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++)
            arr[i] = Integer.parseInt(parts[i].trim());

        int mid = arr.length / 2;

        int[] A = Arrays.copyOfRange(arr, 0, mid);
        int[] B = Arrays.copyOfRange(arr, mid, arr.length);

        Arrays.sort(A);
        Arrays.sort(B);

        halfA.setText(arrayToString(A));
        halfB.setText(arrayToString(B));

        int[] merged = merge(A, B);

        resultArea.setText(arrayToString(merged));
    }

    private int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length)
            result[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];

        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
