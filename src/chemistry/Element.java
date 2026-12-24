package chemistry;

import arithmetic.Range;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import static textops.TextCalculator.padLeft;

/**
 * Represents an element of the periodic table, such as hydrogen or iron. Atomic
 * number, group, period, symbol and name in Latin for each element are loaded
 * from a CSV file in the same package as this class. Names in English and other
 * languages are loaded from resource bundles in the i18n package.
 * @author Alonso del Arte
 */
public class Element {

    private final short num;

    private final String sym;

    private final Group grp;

    private final Period prd;

    private final String nameInLatin;

    private static final Group[] GROUPS = Group.values();

    private static final Period[] PERIODS = Period.values();

    /**
     * The number of known elements as of the time this program was written.
     * This number should be updated for newly discovered elements are given
     * placeholder symbols and names (e.g., "Uue" and "ununennium" for element
     * 119).
     */
    public static final int NUMBER_OF_KNOWN_ELEMENTS = 118;

    private static final Map<Short, Element> ELEMENTS_BY_NUMBER
            = new HashMap<>(NUMBER_OF_KNOWN_ELEMENTS);

    private static final int NUMBER_OF_NAMES = 100
            + 2 * (NUMBER_OF_KNOWN_ELEMENTS - 100);

    private static final Map<String, Element> ELEMENTS_BY_SYMBOL
            = new HashMap<>(NUMBER_OF_NAMES);

    static {
        InputStream source = Element.class.getClassLoader()
                .getResourceAsStream("chemistry/data.csv");
        try {
            assert source != null
                    : "data.csv should be in same directory as class";
            Scanner scanner = new Scanner(source);
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                short num = Short.parseShort(values[0]);
                String sym = values[1];
                Group group = GROUPS[Byte.parseByte(values[2])];
                Period period = PERIODS[Byte.parseByte(values[3]) - 1];
                String name = values[4];
                Element element = new Element(num, sym, group, period, name);
                ELEMENTS_BY_NUMBER.put(num, element);
                ELEMENTS_BY_SYMBOL.put(sym, element);
            }
            scanner.close();
            source.close();
        } catch (IOException ioe) {
            throw new RuntimeException(ioe);
        }
        Element placeholder = new Element((short) 300, "Inv", Group.GROUP1,
                Period.PERIOD1, "invalid");
        String[] tempNames = {"Unn", "Unu", "Unb", "Unt", "Unq", "Unp", "Unh",
                "Uns", "Uno", "Une", "Uun", "Uuu", "Uub", "Uut", "Uuq", "Uup",
                "Uuh", "Uus", "Uuo"};
        for (String key : tempNames) {
            ELEMENTS_BY_SYMBOL.put(key, placeholder);
        }
    }

    /**
     * Retrieves an element by its atomic number.
     * @param number The number for which to retrieve a chemical element by. For
     *               example, 20. Should not be negative, 0 nor greater than
     *               {@link #NUMBER_OF_KNOWN_ELEMENTS}.
     * @return The element. In the example, this would be calcium.
     * @throws NoSuchElementException If {@code number} is negative, 0 or
     * greater than {@code NUMBER_OF_KNOWN_ELEMENTS}.
     */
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
        if (ELEMENTS_BY_SYMBOL.containsKey(symbol)) {
            return ELEMENTS_BY_SYMBOL.get(symbol);
        }
        return new Element((short) 118, symbol, Group.GROUP1, Period.PERIOD1,
                "VALID NOT");
    }

    /**
     * Gives the atomic number of this element. For the example, suppose this
     * element is calcium.
     * @return The atomic number. In the example, this would be 20.
     */
    public short atomicNumber() {
        return this.num;
    }

    /**
     * Gives the atomic symbol of this element. Atomic symbols are based on the
     * Latin names of the elements (see {@link #name()}). For the example,
     * suppose this element is iron.
     * @return The atomic symbol. In the example, this would be "Fe".
     */
    public String atomicSymbol() {
        return this.sym;
    }

    public Group group() {
        return this.grp;
    }

    public Period period() {
        return this.prd;
    }

    /**
     * Gives the name of the element in Latin. For the name of the element in a
     * given locale or in the default locale, use {@link #localizedName(Locale)}
     * or {@link #localizedName()}. For the example, suppose this element is
     * tungsten.
     * @return The name of the element in Latin. For the example, this would be
     * "wolframium".
     */
    public String name() {
        return this.nameInLatin;
    }

    /**
     * Gives the name of the element in the specified locale, drawn from the
     * best matching resource bundle. In the worst case scenario, the best
     * matching resource bundle is for the locale en-US. For the example,
     * suppose this element is the one with atomic number 55, atomic symbol Cs.
     * @param locale The locale for which to get the name of the element. For
     *               example, en-GB.
     * @return The name of the element in {@code locale}, subject to the
     * appropriate resource bundle being available to this program. In the
     * example, this would be "caesium".
     */
    public String localizedName(Locale locale) {
        ResourceBundle res
                = ResourceBundle.getBundle("i18n.ChemicalElements", locale);
        String key = "name" + padLeft(Short.toString(this.num), 3, '0');
        return res.getString(key);
    }

    /**
     * Gives the name of the element in the default locale, drawn from the
     * best matching resource bundle. In the worst case scenario, the best
     * matching resource bundle is for the locale en-US. For the example,
     * suppose this element is the one with atomic number 55, atomic symbol Cs,
     * and suppose your default locale is en-US.
     * @return The name of the element in the default locale. In the example, if
     * the default locale is en-US or if the locale is one for which a better
     * matching resource bundle could not be found, this function would return
     * "cesium".
     */
    public String localizedName() {
        return this.localizedName(Locale.getDefault());
    }

    // TODO: Write tests for this
    public short isotopeNeutronMinimum() {
        return Short.MAX_VALUE;
    }

    // TODO: Write tests for this
    public short isotopeNeutronMaximum() {
        return Short.MIN_VALUE;
    }

    // TODO: Write tests for this
    public Range isotopeCountRange() {
        return new Range(-1, 32768);
    }

    /**
     * Constructs an object to represent an isotope of this element. For the
     * example, suppose this element is iron.
     * @param neutronCount The number of neutrons. For example, 30.
     * @return An {@code Isotope} instance. In the example, this would be Fe-56
     * (26 protons, 30 neutrons).
     * @throws IllegalArgumentException If {@code neutronCount} is negative.
     */
    public Isotope getIsotope(short neutronCount) {
        if (neutronCount < 0) {
            String excMsg = "Neutron count " + neutronCount + " is not valid";
            throw new IllegalArgumentException(excMsg);
        }
        // TODO: Write validation for too low neutron count
        // TODO: Write validation for too high neutron count
        return this.new Isotope(neutronCount);
    }

    private Element(short number, String symbol, Group group, Period period,
                    String name) {
        this.num = number;
        this.sym = symbol;
        this.grp = group;
        this.prd = period;
        this.nameInLatin = name;
    }

    public class Isotope {

        private final short numberOfNeutrons, mass;

        public short massNumber() {
            return this.mass;
        }

        public short neutronCount() {
            return this.numberOfNeutrons;
        }

        // TODO: Write tests for this
        public String toTeXStringAZE() {
            return "SORRY, NOT IMPLEMENTED YET";
        }

        // TODO: Write tests for this
        public String toTeXString() {
            return "IMPLEMENTED NOT YET, SORRY";
        }

        @Override
        public String toString() {
            return Element.this.sym + "-" + this.mass;
        }

        private Isotope(short neutrons) {
            this.numberOfNeutrons = neutrons;
            this.mass = (short) (Element.this.num + this.numberOfNeutrons);
        }

    }

}
