package gr.meallab.api.client;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import gr.meallab.api.model.Meal;
import gr.meallab.api.model.MealSummary;
import gr.meallab.api.model.MealResponse;

/**
 * MealDBClient
 *
 * Υπεύθυνος για την επικοινωνία με το REST API του TheMealDB.
 * Περιλαμβάνει ασφαλές exception handling ώστε η εφαρμογή
 * να μην καταρρέει σε περίπτωση προβλήματος δικτύου ή κακού JSON.
 */
public class MealDBClient {

    private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private final Gson gson = new Gson();

    /**
     * Γενική μέθοδος για GET requests και parsing JSON.
     * Επιστρέφει άδεια λίστα σε περίπτωση οποιουδήποτε σφάλματος.
     */
    public <T> List<T> fetch(String url, Class<T> clazz) {

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(8))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Έλεγχος HTTP status
            if (response.statusCode() != 200) {
                System.err.println("API Error: HTTP " + response.statusCode());
                return Collections.emptyList();
            }

            String json = response.body();

            if (json == null || json.isBlank()) {
                System.err.println("API Error: Empty JSON response");
                return Collections.emptyList();
            }

            MealResponse<T> result = gson.fromJson(
                    json,
                    TypeToken.getParameterized(MealResponse.class, clazz).getType()
            );

            if (result == null || result.getMeals() == null) {
                return Collections.emptyList();
            }

            return result.getMeals();

        } catch (Exception e) {
            System.err.println("API Error: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /** Αναζήτηση με βάση υλικό */
    public List<MealSummary> searchByIngredient(String ingredient) {
        String encoded = URLEncoder.encode(ingredient, StandardCharsets.UTF_8);
        return fetch(BASE_URL + "filter.php?i=" + encoded, MealSummary.class);
    }

    /** Αναζήτηση με βάση όνομα */
    public List<MealSummary> searchByName(String name) {
        String encoded = URLEncoder.encode(name, StandardCharsets.UTF_8);
        return fetch(BASE_URL + "search.php?s=" + encoded, MealSummary.class);
    }

    /** Επιστροφή συνταγής με συγκεκριμένο ID */
    public Meal getMealById(String id) {
        List<Meal> meals = fetch(BASE_URL + "lookup.php?i=" + id, Meal.class);
        return meals.isEmpty() ? null : meals.get(0);
    }

    /** Επιστροφή τυχαίας συνταγής */
    public Meal getRandomMeal() {
        List<Meal> meals = fetch(BASE_URL + "random.php", Meal.class);
        return meals.isEmpty() ? null : meals.get(0);
    }
}
