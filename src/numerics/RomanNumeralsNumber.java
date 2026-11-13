/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package numerics;

import arithmetic.Arithmeticable;
import arithmetic.NotDivisibleException;

/**
 * Holds an integer in Roman numeral representation.
 * @author Alonso del Arte
 */
public class RomanNumeralsNumber implements Arithmeticable<RomanNumeralsNumber>,
        Comparable<RomanNumeralsNumber> {

    // TODO: Write getter or add @Getter annotation
    private final short value;

    private static String process(int digit) {
        return switch (digit) {
            case 0 -> "";
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 9 -> "IX";
            case 10 -> "X";
            case 20 -> "XX";
            case 30 -> "XXX";
            case 40 -> "XL";
            case 50 -> "L";
            case 90 -> "XC";
            case 100 -> "C";
            case 200 -> "CC";
            case 300 -> "CCC";
            case 400 -> "CD";
            case 500 -> "D";
            case 900 -> "CM";
            case 1000 -> "M";
            case 2000 -> "MM";
            case 3000 -> "MMM";
            default -> "???";
        };
    }

    @Override
    public String toString() {
        String unprocessed = Short.toString(this.value);
        int currLen = unprocessed.length();
        String numeral;
        StringBuilder processed = new StringBuilder();
        char digit;
        short multiplier = 1;
        int digitMult, fiveMult;
        while (currLen > 0) {
            numeral = "";
            digit = unprocessed.charAt(--currLen);
            digitMult = (digit - 48) * multiplier;
            if (digit > '4' && digit < '9') {
                fiveMult = 5 * multiplier;
                numeral = process(fiveMult);
                digitMult -= fiveMult;
            }
            numeral = numeral + process(digitMult);
            processed.insert(0, numeral);
            unprocessed = unprocessed.substring(0, currLen);
            multiplier *= 10;
        }
        return processed.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!obj.getClass().equals(this.getClass())) {
            return false;
        }
        return this.value == ((RomanNumeralsNumber) obj).value;
    }

    @Override
    public int hashCode() {
        return this.value;
    }

    @Override
    public RomanNumeralsNumber plus(RomanNumeralsNumber addend) {
        return new RomanNumeralsNumber(this.value + addend.value);
    }

    @Override
    public RomanNumeralsNumber plus(int addend) {
        return new RomanNumeralsNumber(this.value + addend);
    }

    @Override
    public RomanNumeralsNumber negate() {
        String excMsg = "This class can't represent negative numbers";
        throw new UnsupportedOperationException(excMsg);
    }

    @Override
    public RomanNumeralsNumber minus(RomanNumeralsNumber subtrahend) {
        return new RomanNumeralsNumber(this.value - subtrahend.value);
    }

    @Override
    public RomanNumeralsNumber minus(int subtrahend) {
        return new RomanNumeralsNumber(this.value - subtrahend);
    }

    @Override
    public RomanNumeralsNumber times(RomanNumeralsNumber multiplicand) {
        return new RomanNumeralsNumber(this.value * multiplicand.value);
    }

    @Override
    public RomanNumeralsNumber times(int multiplicand) {
        return new RomanNumeralsNumber(this.value * multiplicand);
    }

    @Override
    public RomanNumeralsNumber divides(RomanNumeralsNumber divisor)
            throws NotDivisibleException {
        int remainder = this.value % divisor.value;
        if (remainder == 0) {
            return new RomanNumeralsNumber(this.value / divisor.value);
        } else {
            String excMsg = this.toString() + " divided by "
                    + divisor.toString() + " leaves a remainder of "
                    + remainder;
            throw new NotDivisibleException(excMsg, this, divisor);
        }
    }

    @Override
    public RomanNumeralsNumber divides(int divisor)
            throws NotDivisibleException {
        int remainder = this.value % divisor;
        if (remainder == 0) {
            return new RomanNumeralsNumber(this.value / divisor);
        } else {
            String excMsg = this.toString() + " divided by "
                    + divisor+ " leaves a remainder of " + remainder;
            RomanNumeralsNumber wrappedDivisor
                    = new RomanNumeralsNumber(divisor);
            throw new NotDivisibleException(excMsg, this, wrappedDivisor);
        }
    }

    @Override
    public int compareTo(RomanNumeralsNumber other) {
        return Short.compare(this.value, other.value);
    }

    // STUB TO FAIL THE FIRST TEST
    public static RomanNumeralsNumber parse(String s) {
        return new RomanNumeralsNumber(3999);
    }

    public RomanNumeralsNumber(int n) {
        if (n < 1 || n > 3999) {
            String excMsg = "The number " + n
                    + " is outside the range 1 to 3999";
            throw new ArithmeticException(excMsg);
        }
        this.value = (short) n;
    }

}
