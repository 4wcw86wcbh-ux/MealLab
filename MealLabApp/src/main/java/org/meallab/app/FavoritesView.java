package org.meallab.app;

import gr.meallab.api.model.Meal;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.util.List;

/**
 * FavoritesView
 *
 * Προβάλλει τη λίστα αγαπημένων συνταγών του χρήστη.
 * Η μέθοδος refresh() περιλαμβάνει exception handling ώστε η εφαρμογή
 * να μην κρασάρει σε περίπτωση προβλήματος φόρτωσης.
 */
public class FavoritesView extends VBox {

    private ListView<Meal> listView = new ListView<>();

    public FavoritesView() {
        getChildren().add(listView);
    }

    /**
     * Ενημερώνει την εμφάνιση της λίστας αγαπημένων.
     * Περιλαμβάνει ασφαλή exception handling και ενημερωτικά μηνύματα.
     */
    public void refresh() {
        try {

            List<Meal> favorites = UserLists.getFavorites();

            // Προστασία σε περίπτωση που η λίστα είναι null
            if (favorites == null) {
                showInfo("Favorites list is empty or could not be loaded.");
                listView.getItems().clear();
                return;
            }

            listView.getItems().setAll(favorites);

        } catch (Exception e) {
            e.printStackTrace();
            showError("Failed to load favorites.\nDetails: " + e.getMessage());
        }
    }

    /** Εμφάνιση μηνύματος λάθους */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Favorites View Error");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /** Εμφάνιση ενημερωτικού μηνύματος */
    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
