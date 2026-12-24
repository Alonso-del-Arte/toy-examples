package chemistry;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.ResourceBundle;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static randomness.ExtendedRandom.nextInt;
import static textops.TextCalculator.padLeft;

/**
 * Tests of the Element class. I expect these tests to be run through the
 * auspices of an integrated development environment (IDE) such as JetBrains
 * IntelliJ IDEA. The class under test is configured to find the data.csv file
 * duplicated into the classpath, whereas this test class uses the original file
 * from the source package directory.
 * @author Alonso del Arte
 */
class ElementTest {

    private static final Locale[] LOCALES = Locale.getAvailableLocales();

    private static final Group[] GROUPS = Group.values();

    private static final Period[] PERIODS = Period.values();

    private static final List<ElementShadow> SHADOWS = new ArrayList<>();

    static {
        File file = new File("src/chemistry/data.csv");
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                short num = Short.parseShort(values[0]);
                String sym = values[1];
                Group group = GROUPS[Byte.parseByte(values[2])];
                Period period = PERIODS[Byte.parseByte(values[3]) - 1];
                String name = values[4];
                ElementShadow shadow = new ElementShadow(num, sym, group,
                        period, name);
                SHADOWS.add(shadow);
            }
        } catch (FileNotFoundException cause) {
            String message
                    = "Try running these tests through an IDE like IntelliJ";
            throw new RuntimeException(message, cause);
        }
    }

    @Test
    void testNumberOfKnownElementsConstant() {
        int expected = 118;
        int actual = Element.NUMBER_OF_KNOWN_ELEMENTS;
        assertEquals(expected, actual);
    }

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
        System.out.println("\"" + excMsg + "\"");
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
        System.out.println("\"" + excMsg + "\"");
    }

    @Test
    void testAtomicNumber() {
        System.out.println("atomicNumber");
        for (ElementShadow shadow : SHADOWS) {
            short expected = shadow.atomNum;
            Element instance = Element.getInstance(expected);
            short actual = instance.atomicNumber();
            String message = "Getting atomic number of " + shadow.atomName;
            assertEquals(expected, actual, message);
        }
    }

    /**
     * Test that getInstance( ) rejects excessive atomic numbers. Any value
     * greater than {@link Element#NUMBER_OF_KNOWN_ELEMENTS} is considered
     * excessive. I assume, perhaps incorrectly, that if a new element is
     * discovered, its atomic number will be precisely 1 greater than the
     * element now currently known to have the greatest atomic number.
     */
    @Test
    void testGetInstanceRejectsExcessiveAtomicNumber() {
        int origin = Element.NUMBER_OF_KNOWN_ELEMENTS + 1;
        int bound = -Short.MIN_VALUE;
        short badNumber = (short) nextInt(origin, bound);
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
        System.out.println("\"" + excMsg + "\"");
    }

    @Test
    void testAtomicSymbol() {
        System.out.println("atomicSymbol");
        for (ElementShadow shadow : SHADOWS) {
            short num = shadow.atomNum;
            Element instance = Element.getInstance(num);
            String expected = shadow.atomSym;
            String actual = instance.atomicSymbol();
            String message = "Getting atomic symbol of " + shadow.atomName;
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testGroup() {
        System.out.println("group");
        for (ElementShadow shadow : SHADOWS) {
            short num = shadow.atomNum;
            Element instance = Element.getInstance(num);
            Group expected = shadow.grp();
            Group actual = instance.group();
            String message = "Getting group of " + shadow.atomName;
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testPeriod() {
        System.out.println("period");
        for (ElementShadow shadow : SHADOWS) {
            short num = shadow.atomNum;
            Element instance = Element.getInstance(num);
            Period expected = shadow.prd();
            Period actual = instance.period();
            String message = "Getting period of " + shadow.atomName;
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testName() {
        System.out.println("name");
        for (ElementShadow shadow : SHADOWS) {
            short num = shadow.atomNum;
            Element instance = Element.getInstance(num);
            String expected = shadow.atomName;
            String actual = instance.name();
            String message = "Getting name of element number " + num;
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testLocalizedName() {
        System.out.println("localizedName");
        for (Locale locale : LOCALES) {
            for (ElementShadow shadow : SHADOWS) {
                short num = shadow.atomNum;
                Element instance = Element.getInstance(num);
                String expected = shadow.localizedName(locale);
                String actual = instance.localizedName(locale);
                String message = "Getting name of " + shadow.atomName
                        + " in locale " + locale.getDisplayName();
                assertEquals(expected, actual, message);
            }
        }
    }

    @Test
    void testLocalizedNameForDefaultLocale() {
        Locale initial = Locale.getDefault();
        String initialLocaleName = initial.getDisplayName();
        System.out.println("About to change default locale "
                + initialLocaleName);
        for (Locale locale : LOCALES) {
            Locale.setDefault(locale);
            for (ElementShadow shadow : SHADOWS) {
                short num = shadow.atomNum;
                Element instance = Element.getInstance(num);
                String expected = instance.localizedName(locale);
                String actual = instance.localizedName();
                String message = "Getting name of " + shadow.atomName
                        + " in locale " + locale.getDisplayName()
                        + " as default locale";
                assertEquals(expected, actual, message);
            }
            Locale.setDefault(initial);
        }
        System.out.println("Restored default locale " + initialLocaleName);
    }

    private static void assertFieldsEqual(Element instance,
                                          ElementShadow shadow) {
        String msg = "Checking fields of " + shadow.atomName;
        assertEquals(shadow.atomNum, instance.atomicNumber(), msg);
        assertEquals(shadow.atomSym, instance.atomicSymbol(), msg);
        assertEquals(shadow.grp, instance.group(), msg);
        assertEquals(shadow.prd, instance.period(), msg);
        assertEquals(shadow.atomName, instance.name(), msg);
    }

    @Test
    void testGetInstanceByAtomicSymbol() {
        for (ElementShadow shadow : SHADOWS) {
            String symbol = shadow.atomSym();
            Element instance = Element.getInstance(symbol);
            assertFieldsEqual(instance, shadow);
        }
    }

    // TODO: Test getInstance() by provisional atomic symbol (e.g., Uuo)

    @Test
    void testIsotopeToString() {
        for (ElementShadow shadow : SHADOWS) {
            short number = shadow.atomNum;
            Element element = Element.getInstance(number);
            short neutrons = (short) (number + nextInt(4));
            Element.Isotope instance = element.getIsotope(neutrons);
            int mass = number + neutrons;
            String expected = shadow.atomSym() + "-" + mass;
            String actual = instance.toString();
            String message = "Hyphen notation for " + shadow.atomName
                    + " atom with " + neutrons + " neutrons";
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testIsotopeNeutronCount() {
        for (ElementShadow shadow : SHADOWS) {
            short number = shadow.atomNum;
            Element element = Element.getInstance(number);
            short expected = (short) (number + nextInt(4));
            Element.Isotope instance = element.getIsotope(expected);
            int actual = instance.neutronCount();
            int mass = number + expected;
            String message = "Neutron count for " + shadow.atomSym + "-" + mass
                    + " atom";
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testIsotopeMassNumber() {
        for (ElementShadow shadow : SHADOWS) {
            short number = shadow.atomNum;
            Element element = Element.getInstance(number);
            short neutronCount = (short) (number + nextInt(4));
            Element.Isotope instance = element.getIsotope(neutronCount);
            int expected = number + neutronCount;
            int actual = instance.massNumber();
            String message = "Mass number for " + shadow.atomName
                    + " atom with " + neutronCount + " neutrons, " + number
                    + " protons";
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testGetIsotopeRejectsNegativeNeutronCount() {
        short num = (short) nextInt(Element.NUMBER_OF_KNOWN_ELEMENTS);
        Element instance = Element.getInstance(num);
        short invalidNeutrons = (short) (nextInt() | Short.MIN_VALUE);
        String message = "Neutron count " + invalidNeutrons + " for "
                + instance.name() + " atom should cause an exception";
        Throwable t = assertThrows(IllegalArgumentException.class, () -> {
            Element.Isotope badInstance = instance.getIsotope(invalidNeutrons);
            System.out.println(message + ", not given "
                    + badInstance.toString());
        }, message);
        String excMsg = t.getMessage();
        assert excMsg != null : "Exception message should not be null";
        assert !excMsg.isBlank() : "Exception message should not be blank";
        String numStr = Short.toString(invalidNeutrons);
        String msg = "Exception message should contain \"" + numStr + "\"";
        assert excMsg.contains(numStr) : msg;
        System.out.println("\"" + excMsg + "\"");
    }

    // TODO: Test getIsotope() rejects excessive neutron counts

    private record ElementShadow(short atomNum, String atomSym, Group grp,
                                 Period prd, String atomName) {

        String localizedName(Locale locale) {
            ResourceBundle res
                    = ResourceBundle.getBundle("i18n.ChemicalElements", locale);
            String key = "name" + padLeft(Short.toString(this.atomNum), 3, '0');
            return res.getString(key);
        }

    }

}
