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
        List<Raum> alle = new ArrayList<>();
        for (Gebaeude g : gebaeude) {
            alle.addAll(g.getRaeume());
        }
        return alle;
    }

    public Raum findeRaum(String name) {
        for (Raum raum : getAlleRaeume()) {
            if (raum.getName().equals(name)) {
                return raum;
            }
        }
        throw new IllegalArgumentException("Raum nicht gefunden: " + name);
    }

    public Gebaeude findeGebaeude(String name) {
        for (Gebaeude g : gebaeude) {
            if (g.getName().equals(name)) {
                return g;
            }
        }
        throw new IllegalArgumentException("Gebäude nicht gefunden: " + name);
    }

    public int zaehleRaeume(Fachbereich fachbereich) {
        int anzahl = 0;
        for (Raum raum : getAlleRaeume()) {
            if (raum.getBesitzer() == fachbereich) {
                anzahl++;
            }
        }
        return anzahl;
    }

    public List<Raum> getRaeumeVon(Fachbereich fachbereich) {
        List<Raum> eigene = new ArrayList<>();
        for (Raum raum : getAlleRaeume()) {
            if (raum.getBesitzer() == fachbereich) {
                eigene.add(raum);
            }
        }
        return eigene;
    }
}
