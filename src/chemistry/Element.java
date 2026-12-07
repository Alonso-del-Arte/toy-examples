package chemistry;

import java.util.Locale;
import java.util.NoSuchElementException;

public class Element {

    private final short num;

    // TODO: Write tests for this
    public static Element getInstance(short number) {
        if (number < 1 || number > 255) {
            String excMsg = "Number " + number
                    + " is not a valid atomic number";
            throw new NoSuchElementException(excMsg);
        }
        return new Element(number, "???", Group.GROUP1, Period.PERIOD1,
                "NOT VALID");
    }

    // TODO: Write tests for this
    public static Element getInstance(String symbol) {
        return new Element((short) 0, symbol, Group.GROUP1, Period.PERIOD1,
                "VALID NOT");
    }

    public short atomicNumber() {
        return this.num;
    }

    // TODO: Write tests for this
    public String atomicSymbol() {
        return "Huh?";
    }

    // TODO: Write tests for this
    public Group group() {
        return Group.GROUP1;
    }

    // TODO: Write tests for this
    public Period period() {
        return Period.PERIOD1;
    }

    // TODO: Write tests for this
    public String name() {
        return "??? what ????";
    }

    // TODO: Write tests for this
    public String localizedName(Locale locale) {
        return "DON'T KNOW";
    }

    // TODO: Write tests for this
    public String localizedName() {
        return "DON'T KNOW EITHER";
    }

    private Element(short number, String symbol, Group group, Period period,
                    String name) {
        this.num = number;
    }

    public class Isotope {

        private Isotope(short neutronCount) {
            //
        }

    }

}
