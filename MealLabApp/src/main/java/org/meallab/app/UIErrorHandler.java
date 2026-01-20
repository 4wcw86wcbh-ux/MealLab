package org.meallab.app;

import javafx.scene.control.Alert;

public class UIErrorHandler {

    private static boolean testMode = false;

    public static void setTestMode(boolean enabled) {
        testMode = enabled;
    }

    public static void showError(String message, Exception e) {

        // 🔥 Ασφαλής διαχείριση null exception
        if (e != null) {
            e.printStackTrace();
        }

        // 🔥 Κατά τη διάρκεια test → ΜΗΝ ανοίγεις JavaFX
        if (testMode) {
            return;
        }

        // 🔥 Κανονική λειτουργία JavaFX UI
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Σφάλμα");
        alert.setHeaderText(message);
        alert.setContentText(e != null ? e.getMessage() : "");
        alert.showAndWait();
    }
}

