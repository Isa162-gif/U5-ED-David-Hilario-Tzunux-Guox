package com.isaiassystems.mezn.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.List;

public class MezclaNatural_1Controller {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea runsArea;

    @FXML
    protected void onDetect() {

        String[] parts = inputArea.getText().split(",");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++)
            arr[i] = Integer.parseInt(parts[i].trim());

        List<List<Integer>> runs = detectRuns(arr);

        runsArea.clear();
        runsArea.appendText("Total runs: " + runs.size() + "\n\n");

        int count = 1;
        for (List<Integer> run : runs) {
            runsArea.appendText("Run " + count++ + ": " + run + "\n");
        }
    }

    /* ======== Detect Natural Runs ======== */
    private List<List<Integer>> detectRuns(int[] arr) {

        List<List<Integer>> runs = new ArrayList<>();
        List<Integer> currentRun = new ArrayList<>();

        currentRun.add(arr[0]);

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] >= arr[i - 1]) {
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
}
