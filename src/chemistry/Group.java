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
        switch (this.ordinal()) {
            case 1:
            case 11:
                return "I";
            case 2:
            case 12:
                return "II";
            case 3:
            case 13:
                return "III";
            default:
                return "SORRY, NOT IMPLEMENTED YET";
        }
    }

    public String nomenclatureCAS() {
        return "SORRY, NOT IMPLEMENTED YET";
    }

    public String nomenclatureOldIUPAC() {
        return "SORRY, NOT IMPLEMENTED YET";
    }

}
