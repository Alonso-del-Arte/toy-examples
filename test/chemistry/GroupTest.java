package chemistry;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GroupTest {

    @Test
    void testToStringTransitionGroup() {
        String expected = "_";
        String actual = Group.INNER_TRANSITION.toString();
        assertEquals(expected, actual);
    }

    @Test
    void testToString() {
        System.out.println("toString");
        Group[] groups = Group.values();
        int stop = groups.length;
        for (int i = 1; i < stop; i++) {
            Group group = groups[i];
            String expected = Integer.toString(i);
            String actual = group.toString();
            String message = "toString() for " + group.name();
            assertEquals(expected, actual, message);
        }
    }

    @Test
    void testNomenclatureMendeleevGroupI() {
        String expected = "I";
        String message = Group.GROUP1.name() + " and " + Group.GROUP11.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP1.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP11.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupII() {
        String expected = "II";
        String message = Group.GROUP2.name() + " and " + Group.GROUP12.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP2.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP12.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupIII() {
        String expected = "III";
        String message = Group.GROUP3.name() + " and " + Group.GROUP13.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP3.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP13.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupIV() {
        String expected = "IV";
        String message = Group.GROUP4.name() + " and " + Group.GROUP14.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP4.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP14.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupV() {
        String expected = "V";
        String message = Group.GROUP5.name() + " and " + Group.GROUP15.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP5.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP15.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupVI() {
        String expected = "VI";
        String message = Group.GROUP6.name() + " and " + Group.GROUP16.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP6.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP16.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupVII() {
        String expected = "VII";
        String message = Group.GROUP6.name() + " and " + Group.GROUP16.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP7.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP17.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureMendeleevGroupVIII() {
        String expected = "VIII";
        String message = Group.GROUP8.name() + ", " + Group.GROUP9.name()
                + " and " + Group.GROUP10.name()
                + " should have Mendeleev nomenclature " + expected;
        assertEquals(expected, Group.GROUP8.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP9.nomenclatureMendeleev(), message);
        assertEquals(expected, Group.GROUP10.nomenclatureMendeleev(), message);
    }

    @Test
    void testNoNomenclatureFromMendeleev() {
        String expected = "_";
        String message = Group.INNER_TRANSITION.name() + " and "
                + Group.GROUP18.name()
                + " should have no Mendeleev nomenclature";
        assertEquals(expected, Group.INNER_TRANSITION.nomenclatureMendeleev(),
                message);
        assertEquals(expected, Group.GROUP18.nomenclatureMendeleev(), message);
    }

    @Test
    void testNomenclatureCASGroupIA() {
        String expected = "IA";
        String actual = Group.GROUP1.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP1.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIIA() {
        String expected = "IIA";
        String actual = Group.GROUP2.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP2.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIIIB() {
        String expected = "IIIB";
        String actual = Group.GROUP3.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP3.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIVB() {
        String expected = "IVB";
        String actual = Group.GROUP4.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP4.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVB() {
        String expected = "VB";
        String actual = Group.GROUP5.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP5.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIB() {
        String expected = "VIB";
        String actual = Group.GROUP6.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP6.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIIB() {
        String expected = "VIIB";
        String actual = Group.GROUP7.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP7.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIIIB() {
        String expected = "VIIIB";
        String message = "CAS nomenclature for " + Group.GROUP8.name() + ", "
                + Group.GROUP9.name() + " and " + Group.GROUP10.name()
                + " should be " + expected;
        assertEquals(expected, Group.GROUP8.nomenclatureCAS(), message);
        assertEquals(expected, Group.GROUP9.nomenclatureCAS(), message);
        assertEquals(expected, Group.GROUP10.nomenclatureCAS(), message);
    }

    @Test
    void testNomenclatureCASGroupIB() {
        String expected = "IB";
        String actual = Group.GROUP11.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP11.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIIB() {
        String expected = "IIB";
        String actual = Group.GROUP12.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP12.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIIIA() {
        String expected = "IIIA";
        String actual = Group.GROUP13.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP13.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupIVA() {
        String expected = "IVA";
        String actual = Group.GROUP14.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP14.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVA() {
        String expected = "VA";
        String actual = Group.GROUP15.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP15.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIA() {
        String expected = "VIA";
        String actual = Group.GROUP16.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP16.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIIA() {
        String expected = "VIIA";
        String actual = Group.GROUP17.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP17.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureCASGroupVIIIA() {
        String expected = "VIIIA";
        String actual = Group.GROUP18.nomenclatureCAS();
        String message = "Getting CAS nomenclature for " + Group.GROUP18.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNoCASNomenclature() {
        String expected = "_";
        String actual = Group.INNER_TRANSITION.nomenclatureCAS();
        String message = "Getting CAS nomenclature for "
                + Group.INNER_TRANSITION.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIA() {
        String expected = "IA";
        String actual = Group.GROUP1.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP1.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIIA() {
        String expected = "IIA";
        String actual = Group.GROUP2.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP2.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIIIA() {
        String expected = "IIIA";
        String actual = Group.GROUP3.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP3.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIVA() {
        String expected = "IVA";
        String actual = Group.GROUP4.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP4.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVA() {
        String expected = "VA";
        String actual = Group.GROUP5.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP5.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVIA() {
        String expected = "VIA";
        String actual = Group.GROUP6.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP6.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVIIA() {
        String expected = "VIIA";
        String actual = Group.GROUP7.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP7.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVIII() {
        String expected = "VIII";
        String message = "Old IUPAC nomenclature for " + Group.GROUP8.name()
                + ", " + Group.GROUP9.name() + " and " + Group.GROUP10.name()
                + " should be " + expected;
        assertEquals(expected, Group.GROUP8.nomenclatureOldIUPAC(), message);
        assertEquals(expected, Group.GROUP9.nomenclatureOldIUPAC(), message);
        assertEquals(expected, Group.GROUP10.nomenclatureOldIUPAC(), message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIB() {
        String expected = "IB";
        String actual = Group.GROUP11.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP11.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIIB() {
        String expected = "IIB";
        String actual = Group.GROUP12.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP12.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIIIB() {
        String expected = "IIIB";
        String actual = Group.GROUP13.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP13.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupIVB() {
        String expected = "IVB";
        String actual = Group.GROUP14.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP14.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVB() {
        String expected = "VB";
        String actual = Group.GROUP15.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP15.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVIB() {
        String expected = "VIB";
        String actual = Group.GROUP16.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP16.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroupVIIB() {
        String expected = "VIIB";
        String actual = Group.GROUP17.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP17.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNomenclatureOldIUPACGroup0() {
        String expected = "0";
        String actual = Group.GROUP18.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.GROUP18.name();
        assertEquals(expected, actual, message);
    }

    @Test
    void testNoOldIUPACNomenclature() {
        String expected = "_";
        String actual = Group.INNER_TRANSITION.nomenclatureOldIUPAC();
        String message = "Getting old IUPAC nomenclature for "
                + Group.INNER_TRANSITION.name();
        assertEquals(expected, actual, message);
    }

}
