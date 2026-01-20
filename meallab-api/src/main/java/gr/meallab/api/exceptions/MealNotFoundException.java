package gr.meallab.api.exceptions;

public class MealNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public MealNotFoundException(String message) {
        super(message);
    }
}
