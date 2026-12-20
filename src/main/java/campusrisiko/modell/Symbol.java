package campusrisiko.modell;

public enum Symbol {
    KAFFEE("Kaffee", 4),
    LAPTOP("Laptop", 6),
    SKRIPT("Skript", 8),
    SEMESTERTICKET("Semesterticket (Joker)", 0);

    private final String anzeigename;
    private final int wertBeiDreiGleichen;

    Symbol(String anzeigename, int wertBeiDreiGleichen) {
        this.anzeigename = anzeigename;
        this.wertBeiDreiGleichen = wertBeiDreiGleichen;
    }

    public String getAnzeigename() {
        return anzeigename;
    }

    public int getWertBeiDreiGleichen() {
        return wertBeiDreiGleichen;
    }
}

