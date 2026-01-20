package gr.meallab.api.exceptions;

public class ApiCommunicationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ApiCommunicationException(String message, Throwable cause) {
        super(message, cause);
    }
}
