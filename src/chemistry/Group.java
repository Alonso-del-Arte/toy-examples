package chemistry;

public enum Group {

    INNER_TRANSITION, GROUP1, GROUP2, GROUP3, GROUP4, GROUP5, GROUP6, GROUP7,
    GROUP8, GROUP9, GROUP10, GROUP11, GROUP12, GROUP13, GROUP14, GROUP15,
    GROUP16, GROUP17, GROUP18;

    @Override
    public String toString() {
        if (this.ordinal() == 0) {
            return "_";
        } else {
            return Integer.toString(this.ordinal());
        }
    }

    public String nomenclatureMendeleev() {
        return switch (this.ordinal()) {
            case 0, 18 -> "_";
            case 1, 11 -> "I";
            case 2, 12 -> "II";
            case 3, 13 -> "III";
            case 4, 14 -> "IV";
            case 5, 15 -> "V";
            case 6, 16 -> "VI";
            case 7, 17 -> "VII";
            default -> "VIII";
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
        return switch (this.ordinal()) {
            case 0 -> "_";
            case 1 -> "IA";
            case 2 -> "IIA";
            case 3 -> "IIIA";
            case 4 -> "IVA";
            case 5 -> "VA";
            case 6 -> "VIA";
            case 7 -> "VIIA";
            case 11 -> "IB";
            case 12 -> "IIB";
            case 13 -> "IIIB";
            case 14 -> "IVB";
            case 15 -> "VB";
            case 16 -> "VIB";
            case 17 -> "VIIB";
            case 18 -> "0";
            default -> "VIII";
        };
    }

}
