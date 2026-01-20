package gr.meallab.api.tests;

import gr.meallab.api.model.Meal;
import gr.meallab.api.model.MealResponse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MealResponseTest {

    @Test
    public void testMealResponseStoresListCorrectly() {

        Meal meal = new Meal();
        meal.setIdMeal("10");

        MealResponse<Meal> response = new MealResponse<>();
        response.setMeals(List.of(meal));

        assertNotNull(response.getMeals());
        assertEquals(1, response.getMeals().size());
        assertEquals("10", response.getMeals().get(0).getIdMeal());
    }
}
