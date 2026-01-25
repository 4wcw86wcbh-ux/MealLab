package org.meallab.app;

import java.util.List;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.Meal;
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
 */
public class SearchView extends VBox {

    private static boolean testMode = false;

    private TextField searchField;
    private Button searchButton;
    private Button randomButton;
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

        randomButton = new Button("🎲 Random Meal");
        randomButton.setId("randomButton");

        HBox searchBar = new HBox(10, searchField, searchButton, randomButton);

        resultsList = new ListView<>();
        resultsList.setId("resultsList");

        // Διπλό κλικ → άνοιγμα συνταγής
        resultsList.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                MealSummary selected = resultsList.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    new RecipeDetailsView(selected);
                }
            }
        });

        getChildren().addAll(searchBar, resultsList);

        searchButton.setOnAction(e -> performSearch());
        randomButton.setOnAction(e -> showRandomMeal());
    }

    private void performSearch() {

        resultsList.getItems().clear();
        String query = searchField.getText().trim();

        if (query.isBlank()) {
            showAlert("Empty input", "Please enter a meal name or an ingredient.");
            return;
        }

        try {
            List<MealSummary> byName = api.searchByName(query);

            if (byName != null && !byName.isEmpty()) {
                if (byName.size() == 1) {
                    new RecipeDetailsView(byName.get(0));
                    return;
                }
            }

            List<MealSummary> byIngredient = api.searchByIngredient(query);

            if (byIngredient == null || byIngredient.isEmpty()) {
                showAlert("No results", "No meals found for: " + query);
                return;
            }

            resultsList.getItems().addAll(byIngredient);

        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Error", "Search failed.\n" + ex.getMessage());
        }
    }

    private void showRandomMeal() {
        try {
            Meal meal = api.getRandomMeal();

            if (meal == null) {
                showAlert("No result", "Could not fetch random meal.");
                return;
            }

            new RecipeDetailsView(meal);

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load random meal.\n" + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        if (testMode) {
            System.out.println("[TEST MODE] " + title + ": " + message);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

