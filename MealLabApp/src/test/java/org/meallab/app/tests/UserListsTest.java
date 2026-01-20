package org.meallab.app.tests;

import gr.meallab.api.model.Meal;
import org.junit.jupiter.api.*;
import org.meallab.app.StorageService;
import org.meallab.app.UserLists;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserListsTest {

    @BeforeEach
    void setup() {

        // ✔ Ensure test mode => no JavaFX popups
        StorageService.setTestMode(true);

        // ✔ Clean storage folder before each test
        File folder = new File("user-data");
        if (folder.exists()) {
            for (File f : folder.listFiles()) f.delete();
        }

        // ✔ Reset UserLists internal lists (they are static!)
        UserLists.getFavorites().clear();
        UserLists.getCooked().clear();
    }

    /** ------------------------------------------------------------
     *  TEST 1 – Add to Favorites
     * ------------------------------------------------------------ */
    @Test
    void testAddToFavorites() {

        Meal m = new Meal();
        m.setIdMeal("1");
        m.setStrMeal("Pizza");

        UserLists.addToFavorites(m);

        List<Meal> favs = UserLists.getFavorites();

        assertEquals(1, favs.size());
        assertEquals("Pizza", favs.get(0).getStrMeal());
    }

    /** ------------------------------------------------------------
     *  TEST 2 – Add the same meal twice (should NOT duplicate)
     * ------------------------------------------------------------ */
    @Test
    void testAddDuplicateFavorite() {

        Meal m = new Meal();
        m.setIdMeal("2");
        m.setStrMeal("Burger");

        UserLists.addToFavorites(m);
        UserLists.addToFavorites(m); // duplicate add

        List<Meal> favs = UserLists.getFavorites();

        assertEquals(1, favs.size());
    }

    /** ------------------------------------------------------------
     *  TEST 3 – Move to Cooked → should remove from Favorites
     * ------------------------------------------------------------ */
    @Test
    void testAddToCookedMovesFromFavorites() {

        Meal m = new Meal();
        m.setIdMeal("10");
        m.setStrMeal("Soup");

        UserLists.addToFavorites(m);
        UserLists.addToCooked(m);

        assertEquals(0, UserLists.getFavorites().size());
        assertEquals(1, UserLists.getCooked().size());
    }

    /** ------------------------------------------------------------
     *  TEST 4 – Cooked should avoid duplicates
     * ------------------------------------------------------------ */
    @Test
    void testCookedDoesNotDuplicate() {

        Meal m = new Meal();
        m.setIdMeal("99");
        m.setStrMeal("Steak");

        UserLists.addToCooked(m);
        UserLists.addToCooked(m);

        assertEquals(1, UserLists.getCooked().size());
    }
}
