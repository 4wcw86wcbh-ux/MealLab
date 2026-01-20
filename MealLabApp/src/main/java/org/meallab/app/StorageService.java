package org.meallab.app;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import gr.meallab.api.model.Meal;
import javafx.scene.control.Alert;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * StorageService - πλήρως συμβατό με Unit Tests.
 */
public class StorageService {

    private static final String DATA_DIR = "user-data";
    private static final String FAVORITES_FILE = DATA_DIR + "/favorites.json";
    private static final String COOKED_FILE = DATA_DIR + "/cooked.json";

    private static final Gson gson = new Gson();

    /** ✔ Test mode flag */
    private static boolean testMode = false;

    /** ✔ Set test mode ON/OFF */
    public static void setTestMode(boolean value) {
        testMode = value;
    }

    // Δημιουργία φάκελου
    static {
        new File(DATA_DIR).mkdirs();
    }

    public static void saveFavorites(List<Meal> meals) {
        saveToFile(FAVORITES_FILE, meals, "Αποτυχία αποθήκευσης αγαπημένων!");
    }

    public static void saveCooked(List<Meal> meals) {
        saveToFile(COOKED_FILE, meals, "Αποτυχία αποθήκευσης μαγειρεμένων!");
    }

    public static List<Meal> loadFavorites() {
        return loadFromFile(FAVORITES_FILE, "Αποτυχία φόρτωσης αγαπημένων!");
    }

    public static List<Meal> loadCooked() {
        return loadFromFile(COOKED_FILE, "Αποτυχία φόρτωσης μαγειρεμένων!");
    }

    private static void saveToFile(String path, List<Meal> meals, String message) {
        try (FileWriter writer = new FileWriter(path)) {
            gson.toJson(meals, writer);
        } catch (Exception e) {
            showError(message, e);
        }
    }

    private static List<Meal> loadFromFile(String path, String message) {
        File file = new File(path);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            Type type = new TypeToken<List<Meal>>() {}.getType();
            List<Meal> meals = gson.fromJson(reader, type);
            return meals != null ? meals : new ArrayList<>();
        } catch (Exception e) {
            showError(message, e);
            return new ArrayList<>();
        }
    }

    private static void showError(String message, Exception e) {
        e.printStackTrace();

        // ✔ TEST MODE → No JavaFX
        if (testMode || isTestEnvironment()) {
            System.err.println("[TEST MODE] " + message + " | " + e.getMessage());
            return;
        }

        // Κανονικό UI Alert στο app
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Σφάλμα");
        alert.setHeaderText(message);
        alert.setContentText("Λεπτομέρειες: " + e.getMessage());
        alert.showAndWait();
    }

    private static boolean isTestEnvironment() {
        for (StackTraceElement el : Thread.currentThread().getStackTrace()) {
            if (el.getClassName().startsWith("org.junit")) {
                return true;
            }
        }
        return false;
    }
}

