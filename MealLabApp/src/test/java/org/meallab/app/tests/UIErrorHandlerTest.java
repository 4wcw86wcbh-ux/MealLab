package org.meallab.app.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.meallab.app.UIErrorHandler;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for UIErrorHandler.
 *
 * Ελέγχουμε ότι:
 *  - ΔΕΝ πετάει exceptions όταν το e == null
 *  - ΔΕΝ ανοίγει JavaFX Alert όταν είμαστε σε test mode
 *  - Η μέθοδος εκτελείται χωρίς σφάλματα
 */
public class UIErrorHandlerTest {

    @BeforeEach
    public void setup() {
        // Ενεργοποιούμε test mode για να ΜΗΝ εμφανιστούν JavaFX popups
        UIErrorHandler.setTestMode(true);
    }

    @Test
    public void testShowErrorWithNullExceptionDoesNotThrow() {
        assertDoesNotThrow(() ->
            UIErrorHandler.showError("Test message", null)
        );
    }

    @Test
    public void testShowErrorWithExceptionDoesNotThrow() {
        Exception ex = new Exception("Test exception");
        
        assertDoesNotThrow(() ->
            UIErrorHandler.showError("Test message", ex)
        );
    }

    @Test
    public void testTestModePreventsAlerts() {
        // Απλά ελέγχουμε ότι η κλήση δεν πετάει JavaFX errors
        assertDoesNotThrow(() ->
            UIErrorHandler.showError("Should not open alert", new Exception("x"))
        );
    }
}

