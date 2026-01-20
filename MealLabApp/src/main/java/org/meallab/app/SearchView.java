package org.meallab.app;

import java.util.List;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.MealSummary;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * SearchView
 *
 * Προσφέρει αναζήτηση συνταγών.
 * - Αν γραφτεί όνομα που ταιριάζει σε 1 συνταγή → ανοίγει άμεσα η πλήρης συνταγή
 * - Αν γραφτεί όνομα που ταιριάζει σε ΠΟΛΛΕΣ → θεωρείται υλικό → εμφανίζει λίστα
 * - Αν γραφτεί καθαρά υλικό → εμφανίζει λίστα συνταγών
 * - Αν το input είναι άδειο → εμφανίζει μήνυμα
 */
public class SearchView extends VBox {

    private static boolean testMode = false;

    private TextField searchField;
    private Button searchButton;
    private ListView<MealSummary> resultsList;

    private MealDBClient api = new MealDBClient();

    public static void setTestMode(boolean enabled) {
        testMode = enabled;
    }

    public SearchView() {

        setPadding(new Insets(10));
        setSpacing(10);

        searchField = new TextField();
        searchField.setPromptText("Enter meal name or ingredient");
        searchField.setId("searchField");

        searchButton = new Button("Search");
        searchButton.setId("searchButton");

        HBox searchBar = new HBox(10, searchField, searchButton);

        resultsList = new ListView<>();
        resultsList.setId("resultsList");

        // Διπλό κλικ από λίστα → εμφάνιση λεπτομερειών
        resultsList.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                MealSummary selected = resultsList.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    new RecipeDetailsView(selected);
                }
            }
        });

        getChildren().addAll(searchBar, resultsList);

        // αναζήτηση
        searchButton.setOnAction(e -> performSearch());
    }

    /**
     * Αναζήτηση συνταγών με βάση το input.
     * - Αν είναι όνομα (1 αποτέλεσμα) → άμεση εμφάνιση συνταγής
     * - Αν είναι όνομα με ΠΟΛΛΑ αποτελέσματα → πάει σε αναζήτηση υλικού
     * - Αν είναι υλικό → εμφάνιση λίστας
     */
    private void performSearch() {

        resultsList.getItems().clear();
        String query = searchField.getText().trim();

        // 1) Κενό input
        if (query.isBlank()) {
            showAlert("Empty input", "Please enter a meal name or an ingredient.");
            return;
        }

        try {
            // 2) Αναζήτηση ως ΟΝΟΜΑ ΣΥΝΤΑΓΗΣ
            List<MealSummary> byName = api.searchByName(query);

            if (byName != null && !byName.isEmpty()) {

                // ➤ Αν υπάρχει ΑΚΡΙΒΩΣ 1 συνταγή → είναι όνομα → άνοιξέ την άμεσα
                if (byName.size() == 1) {
                    MealSummary summary = byName.get(0);
                    new RecipeDetailsView(summary);
                    return;
                }

                // ➤ Αν υπάρχουν ΠΟΛΛΕΣ συνταγές → πιθανότατα είναι υλικό (π.χ. "chicken")
                // Άρα πάμε παρακάτω να ψάξουμε ως ΥΛΙΚΟ
            }

            // 3) Αναζήτηση ως ΥΛΙΚΟ
            List<MealSummary> byIngredient = api.searchByIngredient(query);

            if (byIngredient == null || byIngredient.isEmpty()) {
                showAlert("No results", "No meals found using name or ingredient: " + query);
                return;
            }

            // Εμφάνιση λίστας συνταγών (υλικό)
            resultsList.getItems().addAll(byIngredient);

        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Error", "An error occurred while searching.\nDetails: " + ex.getMessage());
        }
    }

    /**
     * Εμφάνιση μηνύματος.
     */
    private void showAlert(String title, String message) {
        if (testMode) {
            System.out.println("[TEST MODE ALERT] " + title + ": " + message);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

