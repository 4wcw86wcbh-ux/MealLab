package gr.meallab.api.model;

public class Meal {
	private String idMeal;
	private String strMeal;
	private String strCategory;
	private String strArea;
	private String strInstructions;
	private String strMealThumb;

	// Για απλότητα δείχνουμε τα πρώτα 5 υλικά, μπορείς να φτιάξεις μέχρι 20
	private String strIngredient1;
	private String strMeasure1;
	private String strIngredient2;
	private String strMeasure2;
	private String strIngredient3;
	private String strMeasure3;
	private String strIngredient4;
	private String strMeasure4;
	private String strIngredient5;
	private String strMeasure5;

	// Getters & Setters
	public String getIdMeal() {
		return idMeal;
	}

	public void setIdMeal(String idMeal) {
		this.idMeal = idMeal;
	}

	public String getStrMeal() {
		return strMeal;
	}

	public void setStrMeal(String strMeal) {
		this.strMeal = strMeal;
	}

	public String getStrCategory() {
		return strCategory;
	}

	public void setStrCategory(String strCategory) {
		this.strCategory = strCategory;
	}

	public String getStrArea() {
		return strArea;
	}

	public void setStrArea(String strArea) {
		this.strArea = strArea;
	}

	public String getStrInstructions() {
		return strInstructions;
	}

	public void setStrInstructions(String strInstructions) {
		this.strInstructions = strInstructions;
	}

	public String getStrMealThumb() {
		return strMealThumb;
	}

	public void setStrMealThumb(String strMealThumb) {
		this.strMealThumb = strMealThumb;
	}

	public String getStrIngredient1() {
		return strIngredient1;
	}

	public void setStrIngredient1(String strIngredient1) {
		this.strIngredient1 = strIngredient1;
	}

	public String getStrMeasure1() {
		return strMeasure1;
	}

	public void setStrMeasure1(String strMeasure1) {
		this.strMeasure1 = strMeasure1;
	}

	public String getStrIngredient2() {
		return strIngredient2;
	}

	public void setStrIngredient2(String strIngredient2) {
		this.strIngredient2 = strIngredient2;
	}

	public String getStrMeasure2() {
		return strMeasure2;
	}

	public void setStrMeasure2(String strMeasure2) {
		this.strMeasure2 = strMeasure2;
	}

	public String getStrIngredient3() {
		return strIngredient3;
	}

	public void setStrIngredient3(String strIngredient3) {
		this.strIngredient3 = strIngredient3;
	}

	public String getStrMeasure3() {
		return strMeasure3;
	}

	public void setStrMeasure3(String strMeasure3) {
		this.strMeasure3 = strMeasure3;
	}

	public String getStrIngredient4() {
		return strIngredient4;
	}

	public void setStrIngredient4(String strIngredient4) {
		this.strIngredient4 = strIngredient4;
	}

	public String getStrMeasure4() {
		return strMeasure4;
	}

	public void setStrMeasure4(String strMeasure4) {
		this.strMeasure4 = strMeasure4;
	}

	public String getStrIngredient5() {
		return strIngredient5;
	}

	public void setStrIngredient5(String strIngredient5) {
		this.strIngredient5 = strIngredient5;
	}

	public String getStrMeasure5() {
		return strMeasure5;
	}

	public void setStrMeasure5(String strMeasure5) {
		this.strMeasure5 = strMeasure5;
	}

	@Override
	public String toString() {
		return strMeal;
	}
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (o == null || getClass() != o.getClass()) return false;

	    Meal meal = (Meal) o;
	    return idMeal != null && idMeal.equals(meal.idMeal);
	}

	@Override
	public int hashCode() {
	    return idMeal != null ? idMeal.hashCode() : 0;
	}

}
