public enum Menu {
    KITZVAOT_V_HATAOT("קצבאות והטבות"),
    ZCHUYOT_V_CHOVOT("זכויות וחובות"),
    DMEY_BITUACH("דמי ביטוח"),
    SIYUA_V_SHIKUM("סיוע, שיקום וסיעוד"),
    LE_MAASIKIM("למעסיקים ולמייצגים"),
    CHUKIM_V_NEHALIM("חוקים ונהלים"),
    OD_AL_BITUACH_LEUMI("עוד על הביטוח הלאומי");

    private final String menuName;

    Menu(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuName() {
        return menuName;
    }
}
