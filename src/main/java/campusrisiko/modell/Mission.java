package campusrisiko.modell;

public abstract class Mission {

    public abstract String getBeschreibung();

    public abstract boolean istErfuellt(Fachbereich fachbereich, Campus campus);

    @Override
    public String toString() {
        return getBeschreibung();
    }
}
