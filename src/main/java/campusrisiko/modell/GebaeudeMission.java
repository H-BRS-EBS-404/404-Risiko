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
        return "Halte " + erstesGebaeude.getName() + " und " + zweitesGebaeude.getName();
    }

    @Override
    public boolean istErfuellt(Fachbereich fachbereich, Campus campus) {
        return fachbereich != null
                && erstesGebaeude.wirdKomplettGehaltenVon(fachbereich)
                && zweitesGebaeude.wirdKomplettGehaltenVon(fachbereich);
    }
}
