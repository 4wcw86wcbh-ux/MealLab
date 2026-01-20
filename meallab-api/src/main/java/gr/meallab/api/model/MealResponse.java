package gr.meallab.api.model;

import java.util.List;

public class MealResponse<T> {
	private List<T> meals;

	public List<T> getMeals() {
		return meals;
	}

	public void setMeals(List<T> meals) {
		this.meals = meals;
	}
}