package org.meallab.app;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;

public class MainView extends BorderPane {

	public MainView() {

	    FavoritesView favoritesView = new FavoritesView();
	    CookedView cookedView = new CookedView();

	    Tab searchTab = new Tab("Search", new SearchView());
	    Tab favoritesTab = new Tab("Favorites", favoritesView);
	    Tab cookedTab = new Tab("Cooked", cookedView);

	    TabPane tabPane = new TabPane(searchTab, favoritesTab, cookedTab);

	    favoritesTab.setOnSelectionChanged(e -> {
	        if (favoritesTab.isSelected()) {
	            favoritesView.refresh();
	        }
	    });

	    cookedTab.setOnSelectionChanged(e -> {
	        if (cookedTab.isSelected()) {
	            cookedView.refresh();
	        }
	    });

	    setCenter(tabPane);
	}
}