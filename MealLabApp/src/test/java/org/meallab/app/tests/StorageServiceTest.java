package org.meallab.app.tests;

import org.junit.jupiter.api.*;
import org.meallab.app.StorageService;
import org.meallab.app.UIErrorHandler;
import gr.meallab.api.model.Meal;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StorageServiceTest {

    private static final String TEST_FOLDER = "user-data";

    @BeforeAll
    public static void disableUI() {
        UIErrorHandler.setTestMode(true);
    }

    @BeforeEach
    public void setup() {
        File folder = new File(TEST_FOLDER);
        if (folder.exists()) {
            for (File f : folder.listFiles()) {
                f.delete();
            }
        }
    }

    @Test
    public void testLoadInvalidJsonReturnsEmptyList() throws Exception {
        FileWriter fw = new FileWriter(TEST_FOLDER + "/favorites.json");
        fw.write("{invalid json");
        fw.close();

        List<Meal> list = StorageService.loadFavorites();

        assertNotNull(list);
        assertEquals(0, list.size());
    }

    @Test
    public void testSaveAndLoadFavorites() {

        Meal m = new Meal();
        m.setIdMeal("1234");
        m.setStrMeal("Test Meal");

        StorageService.saveFavorites(List.of(m));

        List<Meal> loaded = StorageService.loadFavorites();

        assertNotNull(loaded);
        assertEquals(1, loaded.size());
        assertEquals("Test Meal", loaded.get(0).getStrMeal());
    }
}
