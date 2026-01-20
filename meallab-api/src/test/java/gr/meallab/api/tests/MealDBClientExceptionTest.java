package gr.meallab.api.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.MealSummary;

public class MealDBClientExceptionTest {

    @Test
    public void testFetchReturnsEmptyListOnError() {
        
        // δίνουμε σκόπιμα άκυρο URL
        MealDBClient client = new MealDBClient();

        List<MealSummary> result =
                client.fetch("http://invalid-url-xyz12345", MealSummary.class);

        // Αναμενόμενη συμπεριφορά με βάση τον κώδικα του client:
        assertNotNull(result);
        assertEquals(0, result.size(), 
            "fetch() πρέπει να επιστρέφει empty list on error, όχι exception");
    }
}
