package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Raum {

    private final String name;
    private final int x;
    private final int y;
    private final List<Raum> nachbarn = new ArrayList<>();
    private Gebaeude gebaeude;
    private Fachbereich besitzer;
    private int studierende;

    public Raum(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public void verbindeMit(Raum anderer) {
    if (anderer == this || nachbarn.contains(anderer)) {
        return;
    }
    nachbarn.add(anderer);
    anderer.nachbarn.add(this);
    }

    public boolean istNachbarVon(Raum anderer) {
    return nachbarn.contains(anderer);
    }

    public void fuegeStudierendeHinzu(int anzahl) {
    if (anzahl < 0) {
        throw new IllegalArgumentException("Anzahl darf nicht negativ sein");
    }
    studierende = studierende + anzahl;
    }

    public void entferneStudierende(int anzahl) {
    if (anzahl < 0 || anzahl > studierende) {
        throw new IllegalArgumentException("So viele Studierende sind nicht im Raum");
    }
    studierende = studierende - anzahl;
    }

    public List<Raum> getNachbarn() {
        return Collections.unmodifiableList(nachbarn);
    }

    void setStudierende(int anzahl) {
        this.studierende = anzahl;
    }

    void setGebaeude(Gebaeude gebaeude) {
        this.gebaeude = gebaeude;
    }

    public void setBesitzer(Fachbereich besitzer) {
        this.besitzer = besitzer;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Gebaeude getGebaeude() {
        return gebaeude;
    }

    public Fachbereich getBesitzer() {
        return besitzer;
    }

    public int getStudierende() {
        return studierende;
    }

    @Override
    public String toString() {
        return name;
    }
}
