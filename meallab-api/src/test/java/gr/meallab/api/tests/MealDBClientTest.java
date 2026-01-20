package gr.meallab.api.tests;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.Meal;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MealDBClientTest {

    @Test
    public void testGetMealByIdMock() {

        // Δημιουργία mock αντικειμένου
        MealDBClient mockClient = Mockito.mock(MealDBClient.class);

        // Δημιουργία ψεύτικου meal
        Meal meal = new Meal();
        meal.setIdMeal("123");

        // Όταν γίνει κλήση με id 123 → επιστρέφει το meal
        when(mockClient.getMealById("123")).thenReturn(meal);

        // Κλήση της συνάρτησης
        Meal result = mockClient.getMealById("123");

        // Έλεγχος αποτελέσματος
        assertNotNull(result);
        assertEquals("123", result.getIdMeal());
    }

    @Test
    public void testGetMealByIdReturnsNull() {
        MealDBClient mockClient = mock(MealDBClient.class);

        when(mockClient.getMealById("999")).thenReturn(null);

        Meal result = mockClient.getMealById("999");

        assertNull(result);
    }
}
