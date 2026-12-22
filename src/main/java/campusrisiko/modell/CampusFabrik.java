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
        Campus campus = new Campus();

        // A-Komplex
        Gebaeude a = new Gebaeude(A_KOMPLEX, 3);
        Raum a1 = new Raum("A1", 300, 385);
        Raum a2 = new Raum("A2", 186, 385);
        Raum a3 = new Raum("A3", 324, 313);
        Raum a4 = new Raum("A4", 197, 262);
        Raum a6 = new Raum("A6", 92, 385);
        a.fuegeRaumHinzu(a1);
        a.fuegeRaumHinzu(a2);
        a.fuegeRaumHinzu(a3);
        a.fuegeRaumHinzu(a4);
        a.fuegeRaumHinzu(a6);

        // B-Bogen
        Gebaeude b = new Gebaeude(B_BOGEN, 2);
        Raum b1 = new Raum("B1", 354, 80);
        Raum b2 = new Raum("B2", 282, 88);
        Raum b3 = new Raum("B3", 192, 125);
        Raum b4 = new Raum("B4", 124, 193);
        Raum b5 = new Raum("B5", 86, 278);
        b.fuegeRaumHinzu(b1);
        b.fuegeRaumHinzu(b2);
        b.fuegeRaumHinzu(b3);
        b.fuegeRaumHinzu(b4);
        b.fuegeRaumHinzu(b5);

        // Nordost
        Gebaeude nordost = new Gebaeude(NORDOST, 2);
        Raum c1a = new Raum("C1a", 354, 171);
        Raum c1b = new Raum("C1b", 446, 171);
        Raum c2a = new Raum("C2a", 354, 262);
        Raum c2b = new Raum("C2b", 448, 262);
        Raum f = new Raum("F", 736, 262);
        nordost.fuegeRaumHinzu(c1a);
        nordost.fuegeRaumHinzu(c1b);
        nordost.fuegeRaumHinzu(c2a);
        nordost.fuegeRaumHinzu(c2b);
        nordost.fuegeRaumHinzu(f);

        // Süd
        Gebaeude sued = new Gebaeude(SUED, 3);
        Raum e1 = new Raum("E1", 442, 446);
        Raum e2 = new Raum("E2", 582, 448);
        Raum e3 = new Raum("E3", 548, 390);
        Raum g = new Raum("G", 490, 548);
        Raum h = new Raum("H", 354, 548);
        sued.fuegeRaumHinzu(e1);
        sued.fuegeRaumHinzu(e2);
        sued.fuegeRaumHinzu(e3);
        sued.fuegeRaumHinzu(g);
        sued.fuegeRaumHinzu(h);

        // Verbindungen innerhalb der Gebäude
        a1.verbindeMit(a2);
        a2.verbindeMit(a6);
        a1.verbindeMit(a3);
        a4.verbindeMit(a2);

        b1.verbindeMit(b2);
        b2.verbindeMit(b3);
        b3.verbindeMit(b4);
        b4.verbindeMit(b5);

        c1a.verbindeMit(c1b);
        c2a.verbindeMit(c2b);
        c1a.verbindeMit(c2a);
        c1b.verbindeMit(c2b);
        c2b.verbindeMit(f);

        e1.verbindeMit(e2);
        e1.verbindeMit(e3);
        e2.verbindeMit(e3);
        e2.verbindeMit(g);
        e1.verbindeMit(h);
        h.verbindeMit(g);

        // Wege zwischen den Gebäuden
        b5.verbindeMit(a6);
        b1.verbindeMit(c1a);   // Brücke
        a3.verbindeMit(c2a);   // Haupteingang
        a3.verbindeMit(e3);
        h.verbindeMit(c2a);
        h.verbindeMit(b5);     // Weg zum Hintereingang

        campus.fuegeGebaeudeHinzu(a);
        campus.fuegeGebaeudeHinzu(b);
        campus.fuegeGebaeudeHinzu(nordost);
        campus.fuegeGebaeudeHinzu(sued);
        return campus;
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
