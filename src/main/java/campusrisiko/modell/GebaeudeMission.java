package campusrisiko.modell;

public class GebaeudeMission extends Mission {

    private final Gebaeude erstesGebaeude;
    private final Gebaeude zweitesGebaeude;

    public GebaeudeMission(Gebaeude erstesGebaeude, Gebaeude zweitesGebaeude) {
        this.erstesGebaeude = erstesGebaeude;
        this.zweitesGebaeude = zweitesGebaeude;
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
