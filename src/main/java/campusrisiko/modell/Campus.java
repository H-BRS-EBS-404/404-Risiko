package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Campus {

    private final List<Gebaeude> gebaeude = new ArrayList<>();

    public void fuegeGebaeudeHinzu(Gebaeude neuesGebaeude) {
        gebaeude.add(neuesGebaeude);
    }

    public List<Gebaeude> getGebaeude() {
        return Collections.unmodifiableList(gebaeude);
    }

    public List<Raum> getAlleRaeume() {
        // TODO A
        return new ArrayList<>();
    }

    public Raum findeRaum(String name) {
        // TODO A
        return null;
    }

    public Gebaeude findeGebaeude(String name) {
        // TODO A
        return null;
    }

    public int zaehleRaeume(Fachbereich fachbereich) {
        // TODO A
        return 0;
    }

    public List<Raum> getRaeumeVon(Fachbereich fachbereich) {
        // TODO A
        return new ArrayList<>();
    }
}
