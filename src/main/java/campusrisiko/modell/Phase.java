package campusrisiko.modell;

public enum Phase {
    VERSTAERKEN("Verstärken"),
    ANGREIFEN("Angreifen"),
    VERSCHIEBEN("Verschieben");

    private final String anzeigename;

    Phase(String anzeigename) {
        this.anzeigename = anzeigename;
    }

    public String getAnzeigename() {
        return anzeigename;
    }
}
