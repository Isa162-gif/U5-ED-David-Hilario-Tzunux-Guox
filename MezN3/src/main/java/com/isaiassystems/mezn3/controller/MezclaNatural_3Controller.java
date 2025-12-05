package com.isaiassystems.mezn3.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.List;

public class MezclaNatural_3Controller {

    @FXML
    private TextArea inputArea, runsArea, resultArea;

    @FXML
    protected void onProcess() {

        String[] parts = inputArea.getText().split(",");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++)
            arr[i] = Integer.parseInt(parts[i].trim());

        List<List<Integer>> runs = detectRuns(arr);

        runsArea.clear();
        runsArea.appendText("Runs found: " + runs.size() + "\n\n");

        int index = 1;
        for (List<Integer> r : runs)
            runsArea.appendText("Run " + index++ + ": " + r + "\n");

        int[] sorted = naturalMerge(runs);

        resultArea.setText(arrayToString(sorted));
    }

    /* ======== Detect Runs ======== */
    private List<List<Integer>> detectRuns(int[] arr) {

        List<List<Integer>> runs = new ArrayList<>();
        List<Integer> run = new ArrayList<>();

        run.add(arr[0]);

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] >= arr[i - 1]) {
                run.add(arr[i]);
            } else {
                runs.add(new ArrayList<>(run));
                run.clear();
                run.add(arr[i]);
            }
        }

        runs.add(run);
        return runs;
    }

    /* ======== Merge Runs Step by Step ======== */
    private int[] naturalMerge(List<List<Integer>> runs) {

        while (runs.size() > 1) {

            List<List<Integer>> newRuns = new ArrayList<>();

            for (int i = 0; i < runs.size(); i += 2) {

                if (i + 1 < runs.size()) {
                    newRuns.add(merge(runs.get(i), runs.get(i + 1)));
                } else {
                    newRuns.add(runs.get(i));
                }
            }

            runs = newRuns;
        }

        return runs.get(0).stream().mapToInt(x -> x).toArray();
    }

    private List<Integer> merge(List<Integer> a, List<Integer> b) {

        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) result.add(a.get(i++));
            else result.add(b.get(j++));
        }

        while (i < a.size()) result.add(a.get(i++));
        while (j < b.size()) result.add(b.get(j++));

        return result;
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
