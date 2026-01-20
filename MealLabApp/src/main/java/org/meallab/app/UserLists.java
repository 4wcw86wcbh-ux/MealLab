package org.meallab.app;

import gr.meallab.api.model.Meal;
import java.util.ArrayList;
import java.util.List;

public class UserLists {

    private static final List<Meal> favorites = new ArrayList<>();
    private static final List<Meal> cooked = new ArrayList<>();

    static {
        favorites.addAll(StorageService.loadFavorites());
        cooked.addAll(StorageService.loadCooked());
    }

    public static List<Meal> getFavorites() {
        return favorites;
    }

    public static List<Meal> getCooked() {
        return cooked;
    }

    public static void addToFavorites(Meal meal) {
        if (!favorites.contains(meal)) {
            favorites.add(meal);
            StorageService.saveFavorites(favorites);
        }
    }

    public static void addToCooked(Meal meal) {
        if (!cooked.contains(meal)) {
            cooked.add(meal);
            favorites.remove(meal);
            StorageService.saveCooked(cooked);
            StorageService.saveFavorites(favorites);
        }
    }
}

