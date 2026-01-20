package gr.meallab.api.tests;

import gr.meallab.api.model.MealSummary;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MealSummaryTest {

    @Test
    public void testMealSummaryFields() {
        MealSummary summary = new MealSummary();
        summary.setIdMeal("1234");
        summary.setStrMeal("Pizza");
        summary.setStrMealThumb("http://example.com/pizza.jpg");

        assertEquals("1234", summary.getIdMeal());
        assertEquals("Pizza", summary.getStrMeal());
        assertEquals("http://example.com/pizza.jpg", summary.getStrMealThumb());
    }
}
