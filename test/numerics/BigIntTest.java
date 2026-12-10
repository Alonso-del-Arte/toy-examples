package numerics;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static randomness.ExtendedRandom.nextInt;
import static randomness.ExtendedRandom.nextLong;

class BigIntTest {

    @Test
    void testNoTrimNeededForBitGroups() {
        int length = nextInt(2, 8);
        long[] expected = new long[length];
        for (int i = 0; i < length; i++) {
            expected[i] = nextLong();
        }
        if (expected[0] == expected[1]) {
            expected[0] = ~expected[1];
        }
        long[] actual = BigInt.trimRedundantBitGroups(expected);
        String message = "No trim needed for " + Arrays.toString(expected);
        assertArrayEquals(expected, actual, message);
    }

    // TODO: Test trim redundant -1s

    // TODO: Test trim redundant 0s

    // TODO: Test pad to shorter length causes exception

    @Test
    void testPadToSameLengthLeavesUnchanged() {
        int length = nextInt(2, 8);
        long[] expected = new long[length];
        if (expected[0] == expected[1]) {
            expected[0] = ~expected[1];
        }
        long[] actual = BigInt.padToLength(expected, length);
        assertArrayEquals(expected, actual);
    }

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

    private static long[] giveBadBigGroups() {
        return null;
    }

    @Test
    void testConstructorRejectsNullBitGroups() {
        String message = "Null bit groups should cause exception";
        Throwable t = assertThrows(NullPointerException.class, () -> {
            BigInt badResult = new BigInt(giveBadBigGroups());
            System.out.println(message + ", not given result " + badResult);
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        System.out.println("\"" + excMsg + "\"");
    }

}
