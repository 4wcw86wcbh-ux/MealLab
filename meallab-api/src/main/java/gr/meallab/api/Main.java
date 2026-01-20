package gr.meallab.api;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.Meal;
import gr.meallab.api.model.MealSummary;

import java.util.List;

public class Main {
	public static void main(String[] args) {

		MealDBClient api = new MealDBClient();

		// Αναζήτηση συνταγών με υλικό "chicken"
		System.out.println("=== Search by ingredient 'beef' ===");
		List<MealSummary> meals = api.searchByIngredient("beef");
		if (meals != null) {
			for (MealSummary m : meals) {
				System.out.println(m.getStrMeal());
			}
		}

		// Τυχαία συνταγή
		System.out.println("\n=== Random Meal ===");
		Meal random = api.getRandomMeal();
		if (random != null) {
			System.out.println("Random Meal: " + random.getStrMeal());
			System.out.println("Category: " + random.getStrCategory());
			System.out.println("Instructions: " + random.getStrInstructions());
		}
	}
}
