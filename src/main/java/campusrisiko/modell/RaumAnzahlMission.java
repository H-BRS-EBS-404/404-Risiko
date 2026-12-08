package campusrisiko.modell;

public class RaumAnzahlMission extends Mission {

    private final int anzahl;

    public RaumAnzahlMission(int anzahl) {
        this.anzahl = anzahl;
    }

    @Override
    public String getBeschreibung() {
        // TODO C
        return "";
    }

    @Override
    public boolean istErfuellt(Fachbereich fachbereich, Campus campus) {
        // TODO C
        return false;
    }
}
