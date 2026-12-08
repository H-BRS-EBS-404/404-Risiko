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
        // TODO C
        return new ArrayList<>();
    }
}
