package gr.meallab.api.model;

public class MealSummary {

    private String idMeal;
    private String strMeal;
    private String strMealThumb;

    // Getters
    public String getIdMeal() {
        return idMeal;
    }

    public String getStrMeal() {
        return strMeal;
    }

    public String getStrMealThumb() {
        return strMealThumb;
    }

    // Setters
    public void setIdMeal(String idMeal) {
        this.idMeal = idMeal;
    }

    public void setStrMeal(String strMeal) {
        this.strMeal = strMeal;
    }

    public void setStrMealThumb(String strMealThumb) {
        this.strMealThumb = strMealThumb;
    }

    // 👇 ΠΡΕΠΕΙ ΝΑ ΕΙΝΑΙ ΜΕΣΑ ΣΤΗΝ ΚΛΑΣΗ
    @Override
    public String toString() {
        return strMeal;
    }
}

