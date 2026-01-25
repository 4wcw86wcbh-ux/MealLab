package org.meallab.app;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.Meal;
import gr.meallab.api.model.MealSummary;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class RecipeDetailsView {

    private MealDBClient api = new MealDBClient();

    // Constructor από MealSummary
    public RecipeDetailsView(MealSummary summary) {
        Meal meal = api.getMealById(summary.getIdMeal());
        if (meal == null) {
            return;
        }
        buildUI(meal);
    }

    // Constructor για Random Meal
    public RecipeDetailsView(Meal meal) {
        if (meal == null) {
            return;
        }
        buildUI(meal);
    }

    // Κοινή λογική UI
    private void buildUI(Meal meal) {

        Stage stage = new Stage();
        stage.setTitle(meal.getStrMeal());

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        Label title = new Label(meal.getStrMeal());
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        ImageView imageView = new ImageView();
        if (meal.getStrMealThumb() != null) {
            Image image = new Image(meal.getStrMealThumb(), true);
            imageView.setImage(image);
            imageView.setFitWidth(400);
            imageView.setPreserveRatio(true);
        }

        Button favoriteButton = new Button("Add to Favorites");
        Button cookedButton = new Button("Mark as Cooked");

        HBox buttonsBox = new HBox(10, favoriteButton, cookedButton);
        favoriteButton.setOnAction(e -> UserLists.addToFavorites(meal));
        cookedButton.setOnAction(e -> UserLists.addToCooked(meal));

        Label ingredientsTitle = new Label("Ingredients");
        ingredientsTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox ingredientsBox = new VBox(5);
        for (int i = 1; i <= 20; i++) {
            try {
                String ingredient = (String) Meal.class
                        .getMethod("getStrIngredient" + i)
                        .invoke(meal);

                String measure = (String) Meal.class
                        .getMethod("getStrMeasure" + i)
                        .invoke(meal);

                if (ingredient != null && !ingredient.isBlank()) {
                    Label item = new Label("• " + ingredient +
                            (measure != null && !measure.isBlank() ? " – " + measure : ""));
                    ingredientsBox.getChildren().add(item);
                }
            } catch (Exception ignored) {}
        }

        Label instructions = new Label(meal.getStrInstructions());
        instructions.setWrapText(true);

        ScrollPane scrollPane = new ScrollPane(instructions);
        scrollPane.setFitToWidth(true);

        root.getChildren().addAll(
                title,
                imageView,
                buttonsBox,
                ingredientsTitle,
                ingredientsBox,
                scrollPane
        );

        Scene scene = new Scene(root, 500, 600);
        stage.setScene(scene);
        stage.show();
    }
}

