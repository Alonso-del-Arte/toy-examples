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
        switch (this.ordinal()) {
            case 1:
                return "IA";
            case 2:
                return "IIA";
            case 3:
                return "IIIB";
            default:
                return "? HUH ?";
        }
    }

    public String nomenclatureOldIUPAC() {
        return "SORRY, NOT IMPLEMENTED YET";
    }

}
