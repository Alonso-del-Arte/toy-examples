package chemistry;

import numerics.RomanNumeralsNumber;

public enum Group {

    /**
     * The inner transition metals: lanthanides and actinides.
     */
    INNER_TRANSITION,

    /**
     * Group 1 elements: hydrogen and the alkali metals. Mendeleev nomenclature
     * I, CAS and old IUPAC nomenclature IA. Sometimes called the lithium group.
     */
    GROUP1,

    /**
     * Group 2 elements, the alkaline earth metals. Mendeleev nomenclature II,
     * CAS and old IUPAC nomenclature IIA. Sometimes called the beryllium group.
     */
    GROUP2,

    /**
     * Group 3 elements, the scandium group. Mendeleev nomenclature III, CAS
     * nomenclature IIIB, old IUPAC nomenclature IIIA.
     */
    GROUP3,

    /**
     * Group 4 elements. Mendeleev nomenclature IV, CAS nomenclature IVB, old
     * IUPAC nomenclature IVA.
     */
    GROUP4,

    /**
     * Group 5 elements. Mendeleev nomenclature V, CAS nomenclature VB, old
     * IUPAC nomenclature VA.
     */
    GROUP5,

    /**
     * Group 6 elements. Mendeleev nomenclature VI, CAS nomenclature VIB, old
     * IUPAC nomenclature VIA.
     */
    GROUP6,

    /**
     * Group 7 elements. Mendeleev nomenclature VII, CAS nomenclature VIIB, old
     * IUPAC nomenclature VIIA.
     */
    GROUP7,

    GROUP8, GROUP9, GROUP10, GROUP11, GROUP12, GROUP13, GROUP14, GROUP15,
    GROUP16, GROUP17,

    /**
     * Group 18, the noble gases. CAS nomenclature VIIIA, old IUPAC nomenclature
     * 0.
     */
    GROUP18;

    @Override
    public String toString() {
        if (this.ordinal() == 0) {
            return "_";
        } else {
            return Integer.toString(this.ordinal());
        }
    }

    public String nomenclatureMendeleev() {
        int ord = this.ordinal();
        return switch (ord) {
            case 0, 18 -> "_";
            case 9, 10 -> "VIII";
            default -> {
                int n = this.ordinal() % 10;
                yield new RomanNumeralsNumber(n).toString();
            }
        };
    }

    public String nomenclatureCAS() {
        return switch (this.ordinal()) {
            case 0 -> "_";
            case 1 -> "IA";
            case 2 -> "IIA";
            case 3 -> "IIIB";
            case 4 -> "IVB";
            case 5 -> "VB";
            case 6 -> "VIB";
            case 7 -> "VIIB";
            case 11 -> "IB";
            case 12 -> "IIB";
            case 13 -> "IIIA";
            case 14 -> "IVA";
            case 15 -> "VA";
            case 16 -> "VIA";
            case 17 -> "VIIA";
            case 18 -> "VIIIA";
            default -> "VIIIB";
        };
    }

    public String nomenclatureOldIUPAC() {
        int ord = this.ordinal();
        return switch (ord) {
            case 0 -> "_";
            case 8, 9, 10 -> "VIII";
            case 18 -> "0";
            default -> {
                char letter = (char) ('A' + ord / 10);
                int ordAdjust = (letter == 'B') ? 10 : 0;
                int n = ord - ordAdjust;
                yield new RomanNumeralsNumber(n).toString() + letter;
            }
        };
    }

}
