package campusrisiko.modell;

import java.util.ArrayList;
import java.util.List;

public final class CampusFabrik {

    public static final String A_KOMPLEX = "A-Komplex";
    public static final String B_BOGEN = "B-Bogen";
    public static final String NORDOST = "Nordost";
    public static final String SUED = "Süd";

    private CampusFabrik() {
    }

    public static Campus erstelleStandardCampus() {
        // TODO A: Räume und Verbindungen siehe AUFGABEN.md
        return new Campus();
    }

    public static List<Mission> erstelleMissionen(Campus campus) {
        List<Mission> missionen = new ArrayList<>();
        if (campus == null) {
            return missionen;
        }
        Gebaeude bBogen = campus.findeGebaeude(B_BOGEN);
        Gebaeude nordost = campus.findeGebaeude(NORDOST);
        if (bBogen != null && nordost != null) {
            missionen.add(new GebaeudeMission(bBogen, nordost));
        }
        missionen.add(new RaumAnzahlMission(12));
        Raum a1 = campus.findeRaum("A1");
        Raum h = campus.findeRaum("H");
        if (a1 != null && h != null) {
            missionen.add(new SchluesselraumMission(List.of(a1, h)));
        }
        return missionen;
    }
}
