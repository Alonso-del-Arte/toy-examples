package chemistry;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Map;
import java.util.Scanner;

public class Element {

    private final short num;

    private final String sym;

    private static final Group[] GROUPS = Group.values();

    private static final Period[] PERIODS = Period.values();

    // TODO: Write a test for this
    public static final int NUMBER_OF_KNOWN_ELEMENTS = Byte.MIN_VALUE;

    private static final Map<Short, Element> ELEMENTS_BY_NUMBER
            = new HashMap<>(118);

    private static final Map<String, Element> ELEMENTS_BY_SYMBOL
            = new HashMap<>(118);

    static {
        File file = new File("src/chemistry/data.csv");
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                short num = Short.parseShort(values[0]);
                String sym = values[1];
                Group group = GROUPS[Byte.parseByte(values[2])];
                Period period = PERIODS[Byte.parseByte(values[3])];
                String name = values[4];
                Element element = new Element(num, sym, group, period, name);
                ELEMENTS_BY_NUMBER.put(num, element);
            }
        } catch (FileNotFoundException cause) {
            throw new RuntimeException(cause);
        }
    }

    // TODO: Write tests for this
    public static Element getInstance(short number) {
        if (ELEMENTS_BY_NUMBER.containsKey(number)) {
            return ELEMENTS_BY_NUMBER.get(number);
        } else {
            String excMsg = "Atomic number " + number
                    + " is not known to be valid";
            throw new NoSuchElementException(excMsg);
        }
    }

    // TODO: Write tests for this
    public static Element getInstance(String symbol) {
        return new Element((short) 0, symbol, Group.GROUP1, Period.PERIOD1,
                "VALID NOT");
    }

    public short atomicNumber() {
        return this.num;
    }

    public String atomicSymbol() {
        return this.sym;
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
        this.sym = symbol;
    }

    public class Isotope {

        private Isotope(short neutronCount) {
            //
        }

    }

}
