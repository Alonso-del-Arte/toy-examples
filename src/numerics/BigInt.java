package numerics;

import arithmetic.NotDivisibleException;

/**
 * Represents an integer that is potentially much larger than what a {@code
 * long} can hold. This one is a toy example because Java has had {@code
 * java.math.BigInteger} since Version 1.1.
 * @author Alonso del Arte
 */
public class BigInt implements Comparable<BigInt> {

    private final long[] partials;

    // TODO: Write tests for this
    static long[] trimRedundantBitGroups(long[] bitGroups) {
        return bitGroups;
    }

    // TODO: Write tests for this
    static long[] padToLength(long[] bitGroups, int length) {
        return bitGroups;
    }

    // TODO: Write tests for this
    public static BigInt parse(String s) {
        if (s == null) {
            String excMsg = "String should not be null";
            throw new NullPointerException(excMsg);
        }
        long[] array = {0L, -1L};
        return new BigInt(array);
    }

    // TODO: Write tests for this
    public static BigInt parse(String s, byte radix) {
        if (s == null) {
            String excMsg = "String should not be null";
            throw new NullPointerException(excMsg);
        }
        long[] array = {0L, -1L};
        return new BigInt(array);
    }

    // TODO: Write tests for this
    public static BigInt valueOf(long num) {
        long[] array = {0L, -1L, 0L};
        return new BigInt(array);
    }

    // TODO: Write tests for this
    public BigInt plus(BigInt addend) {
        return this;
    }

    // TODO: Write tests for this
    public BigInt negate() {
        return this;
    }

    // TODO: Write tests for this
    public BigInt minus(BigInt minuend) {
        return this;
    }

    // TODO: Write tests for this
    public BigInt times(BigInt multiplicand) {
        return this;
    }

    // TODO: Write tests for this
    public BigInt divides(BigInt divisor) throws NotDivisibleException {
        return this;
    }

    // TODO: Write tests for this
    public int compareTo(BigInt other) {
        return 0;
    }

    public BigInt(long... bitGroups) {
        if (bitGroups == null) {
            String excMsg = "Bit groups should not be null";
            throw new NullPointerException(excMsg);
        }
        this.partials = new long[]{Long.MAX_VALUE};
    }

}
