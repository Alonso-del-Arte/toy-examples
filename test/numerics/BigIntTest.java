package numerics;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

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

}
