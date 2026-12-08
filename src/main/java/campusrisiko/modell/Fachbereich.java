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

    public void nimmKarte(Campuskarte karte) {
        // TODO C
    }

    public void gibKartenAb(List<Campuskarte> karten) {
        // TODO C
    }

    public List<Campuskarte> gibAlleKartenAb() {
        // TODO C
        return new ArrayList<>();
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
