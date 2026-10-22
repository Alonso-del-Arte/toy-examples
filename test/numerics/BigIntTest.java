package numerics;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static randomness.ExtendedRandom.nextInt;

class BigIntTest {

    @Test
    void testParseRejectsNullString() {
        String message = "Null String should cause exception";
        Throwable t = assertThrows(NullPointerException.class, () -> {
            BigInt badResult = BigInt.parse(null);
            System.out.println(message + ", not given result " + badResult);
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        System.out.println("\"" + excMsg + "\"");
    }

    @Test
    void testParseByRadixRejectsNullString() {
        byte radix = (byte) nextInt(2, 36);
        String message = "Null String with radix " + radix
                + " should cause exception";
        Throwable t = assertThrows(NullPointerException.class, () -> {
            BigInt badResult = BigInt.parse(null, radix);
            System.out.println(message + ", not given result " + badResult);
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        System.out.println("\"" + excMsg + "\"");
    }

}
