package campusrisiko.modell;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Fachbereich {

    private final String name;
    private final Color farbe;
    private final List<Campuskarte> handkarten = new ArrayList<>();
    private Mission mission;
    private boolean ausgeschieden;


    public Fachbereich(String name, Color farbe) {
        this.name = name;
        this.farbe = farbe;
    }

    public java.util.List<Campuskarte> getKarten() {
        return getHandkarten();
    }

    public void nimmKarte(Campuskarte karte) {
        if (karte != null && !handkarten.contains(karte)) {
            handkarten.add(karte);
        }
    }

    public void fuegeKarteHinzu(Campuskarte karte) {
        nimmKarte(karte);
    }

    public void entferneKarte(Campuskarte karte) {
        if (karte != null) {
            handkarten.remove(karte);
        }
    }

    public void entferneKarten(java.util.List<Campuskarte> zuEntfernen) {
        if (zuEntfernen != null) {
            handkarten.removeAll(zuEntfernen);
        }
    }

    public List<Campuskarte> getHandkarten() {
        return Collections.unmodifiableList(handkarten);
    }

    public void scheideAus() {
        ausgeschieden = true;
    }

    public boolean istAusgeschieden() {
        return ausgeschieden;
    }

    public void setMission(Mission mission) {
        this.mission = mission;
    }

    public Mission getMission() {
        return mission;
    }

    public String getName() {
        return name;
    }

    public Color getFarbe() {
        return farbe;
    }

    @Override
    public String toString() {
        return name;
    }
}
