package org.meallab.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

	@Override
	public void start(Stage stage) {
	    stage.setScene(new Scene(new MainView(), 800, 600));
	    stage.setTitle("Meal Lab App");

	    stage.setOnCloseRequest(e -> {
	        // 🔽 ΑΠΟΘΗΚΕΥΣΗ ΠΡΙΝ ΤΟ ΚΛΕΙΣΙΜΟ 🔽
	        StorageService.saveFavorites(UserLists.getFavorites());
	        StorageService.saveCooked(UserLists.getCooked());

	        System.exit(0);
	    });

	    stage.show();
	}

    public static void main(String[] args) {
        launch(args);
    }
}
