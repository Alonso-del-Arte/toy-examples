package chemistry;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static randomness.ExtendedRandom.nextInt;

class ElementTest {

    @Test
    void testGetInstanceRejectsNegativeAtomicNumber() {
        short badNumber = (short) (nextInt() | Short.MIN_VALUE);
        String message = "Invalid atomic number " + badNumber
                + " should cause exception";
        Throwable t = assertThrows(NoSuchElementException.class, () -> {
            Element badInstance = Element.getInstance(badNumber);
            System.out.println(message + ", not given " + badInstance);
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        String numStr = Short.toString(badNumber);
        String containsMsg = "Exception message should contain \"" + numStr
                + "\"";
        assert excMsg.contains(numStr) : containsMsg;
    }

    @Test
    void testGetInstanceRejectsAtomicNumberZero() {
        short badNumber = (short) 0;
        String message = "Invalid atomic number " + badNumber
                + " should cause exception";
        Throwable t = assertThrows(NoSuchElementException.class, () -> {
            Element badInstance = Element.getInstance(badNumber);
            System.out.println(message + ", not given " + badInstance);
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        String numStr = Short.toString(badNumber);
        String containsMsg = "Exception message should contain \"" + numStr
                + "\"";
        assert excMsg.contains(numStr) : containsMsg;
    }

}
