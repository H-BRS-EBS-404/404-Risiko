package campusrisiko.modell;

public class RaumAnzahlMission extends Mission {

    private final int anzahl;

    public RaumAnzahlMission(int anzahl) {
        this.anzahl = anzahl;
    }

    @Override
    public String getBeschreibung() {
        return "Halte " + anzahl + " Räume";
    }

    @Override
    public boolean istErfuellt(Fachbereich fachbereich, Campus campus) {
        return fachbereich != null && campus != null
                && campus.zaehleRaeume(fachbereich) >= anzahl;
    }
}
