package gr.meallab.api.tests;

import gr.meallab.api.model.Meal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MealTest {

    @Test
    public void testMealFields() {
        Meal meal = new Meal();
        meal.setIdMeal("999");
        meal.setStrMeal("Burger");
        meal.setStrCategory("Fast Food");

        assertEquals("999", meal.getIdMeal());
        assertEquals("Burger", meal.getStrMeal());
        assertEquals("Fast Food", meal.getStrCategory());
    }
}
