package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Gebaeude {

    private final String name;
    private final int bonus;
    private final List<Raum> raeume = new ArrayList<>();

    public Gebaeude(String name, int bonus) {
        this.name = name;
        this.bonus = bonus;
    }

    public void fuegeRaumHinzu(Raum raum) {
        // TODO A
    }

    public boolean wirdKomplettGehaltenVon(Fachbereich fachbereich) {
        // TODO A
        return false;
    }

    public String getName() {
        return name;
    }

    public int getBonus() {
        return bonus;
    }

    public List<Raum> getRaeume() {
        return Collections.unmodifiableList(raeume);
    }

    @Override
    public String toString() {
        return name;
    }
}
