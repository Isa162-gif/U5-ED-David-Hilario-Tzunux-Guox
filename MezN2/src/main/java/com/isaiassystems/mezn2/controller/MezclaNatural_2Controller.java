package com.isaiassystems.mezn2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.List;

public class MezclaNatural_2Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    protected void onSort() {

        String[] words = inputArea.getText().split(",");

        for (int i = 0; i < words.length; i++)
            words[i] = words[i].trim();

        String[] sorted = naturalMergeSort(words);

        StringBuilder sb = new StringBuilder();
        for (String s : sorted) sb.append(s).append("\n");

        outputArea.setText(sb.toString());
    }

    /* ========== Natural MergeSort ========== */

    private String[] naturalMergeSort(String[] arr) {

        if (arr.length <= 1)
            return arr;

        List<List<String>> runs = detectRuns(arr);

        while (runs.size() > 1) {

            List<List<String>> newRuns = new ArrayList<>();

            for (int i = 0; i < runs.size(); i += 2) {

                if (i + 1 < runs.size()) {
                    newRuns.add(merge(runs.get(i), runs.get(i + 1)));
                } else {
                    newRuns.add(runs.get(i));
                }
            }

            runs = newRuns;
        }

        return runs.get(0).toArray(new String[0]);
    }

    private List<List<String>> detectRuns(String[] arr) {

        List<List<String>> runs = new ArrayList<>();
        List<String> currentRun = new ArrayList<>();

        currentRun.add(arr[0]);

        for (int i = 1; i < arr.length; i++) {

            if (arr[i].compareToIgnoreCase(arr[i - 1]) >= 0) {
                currentRun.add(arr[i]);
            } else {
                runs.add(new ArrayList<>(currentRun));
                currentRun.clear();
                currentRun.add(arr[i]);
            }
        }

        runs.add(new ArrayList<>(currentRun));
        return runs;
    }

    private List<String> merge(List<String> a, List<String> b) {

        List<String> result = new ArrayList<>();

        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {

            if (a.get(i).compareToIgnoreCase(b.get(j)) <= 0) {
                result.add(a.get(i++));
            } else {
                result.add(b.get(j++));
            }
        }

        while (i < a.size()) result.add(a.get(i++));
        while (j < b.size()) result.add(b.get(j++));

        return result;
    }
}
