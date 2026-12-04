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

    // TODO: Test known valid atomic numbers 1 to 118

    /**
     * Test that getInstance( ) rejects excessive atomic numbers. We assume any
     * number greater than 255 is excessive. This is an arbitrary threshold, but
     * one unlikely to be exceeded any time soon.
     */
    @Test
    void testGetInstanceRejectsExcessiveAtomicNumber() {
        short badNumber = (short) ((nextInt() | 256) & Short.MAX_VALUE);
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

    private static class ElementShadow {

        final short atNum;

        final String atSym;

        final Group grp;

        final Period prd;

        final String atName;

        ElementShadow(short number, String symbol, Group group, Period period,
                      String name) {
            this.atNum = number;
            this.atSym = symbol;
            this.grp = group;
            this.prd = period;
            this.atName = name;
        }

    }

}
