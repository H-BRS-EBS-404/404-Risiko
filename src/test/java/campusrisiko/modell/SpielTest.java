package campusrisiko.modell;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests der Spielregeln – ganz ohne Fenster.
 * Damit die Tests immer gleich ausgehen, legen wir Besitzer und Würfel selbst fest.
 */
class SpielTest {

    private Campus campus;
    private Fachbereich informatik;
    private Fachbereich bwl;

    @BeforeEach
    void vorbereiten() {
        campus = CampusFabrik.erstelleStandardCampus();
        informatik = new Fachbereich("Informatik", Color.BLUE);
        bwl = new Fachbereich("BWL", Color.GREEN);
    }

    /** Erstellt ein Spiel; Informatik ist zuerst dran. */
    private Spiel erstelleSpiel(int... wuerfe) {
        return new Spiel(campus, CampusFabrik.erstelleMissionen(campus), List.of(informatik, bwl),
                new FesterWuerfel(wuerfe), new Random(42));
    }

    /** Gibt alle Räume BWL (je 1 Studierender) und danach die genannten Räume Informatik. */
    private void verteile(String... raeumeFuerInformatik) {
        for (Raum raum : campus.getAlleRaeume()) {
            raum.setBesitzer(bwl);
            raum.setStudierende(1);
        }
        for (String name : raeumeFuerInformatik) {
            campus.findeRaum(name).setBesitzer(informatik);
        }
    }

    private Raum raum(String name) {
        return campus.findeRaum(name);
    }

    /** Verteilt alle Verstärkungen, damit das Spiel in der Angriffsphase ist. */
    private void springeZumAngriff(Spiel spiel, Raum eigenerRaum) throws UngueltigerZugException {
        spiel.setzeStudierende(eigenerRaum, spiel.getVerbleibendeVerstaerkung());
    }

    // ---------- Verstärkung ----------

    @Test
    void mindestensDreiStudierendeProRunde() {
        Spiel spiel = erstelleSpiel();
        verteile("A1", "G");
        assertEquals(3, spiel.berechneVerstaerkung(informatik));
    }

    @Test
    void gebaeudeBonusFuerKompletteGruppe() {
        Spiel spiel = erstelleSpiel();
        verteile("B1", "B2", "B3", "B4", "B5");
        assertEquals(3 + 2, spiel.berechneVerstaerkung(informatik)); // Minimum 3 + Bonus B-Bogen
    }

    @Test
    void mehrRaeumeGebenMehrStudierende() {
        Spiel spiel = erstelleSpiel();
        verteile("A1", "A2", "A3", "A4", "A6", "B1", "B2", "B3", "B4");
        assertEquals(9 / 3 + 3, spiel.berechneVerstaerkung(informatik)); // 9 Räume / 3 + Bonus A-Komplex
    }

    @Test
    void manKannNurInEigeneRaeumeSetzen() {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        assertThrows(UngueltigerZugException.class, () -> spiel.setzeStudierende(raum("G"), 1));
    }

    // ---------- Karten tauschen ----------

    @Test
    void selbstAusgewaehlteKartenTauschen() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        Campuskarte k1 = new Campuskarte(null, Symbol.KAFFEE);
        Campuskarte k2 = new Campuskarte(null, Symbol.LAPTOP);
        Campuskarte k3 = new Campuskarte(null, Symbol.SKRIPT);
        Campuskarte k4 = new Campuskarte(null, Symbol.KAFFEE);
        for (Campuskarte k : List.of(k1, k2, k3, k4)) {
            informatik.nimmKarte(k);
        }
        int vorher = spiel.getVerbleibendeVerstaerkung();

        spiel.tauscheKarten(List.of(k1, k2, k3));

        assertEquals(vorher + 10, spiel.getVerbleibendeVerstaerkung());
        assertEquals(List.of(k4), informatik.getHandkarten());
    }

    @Test
    void ungueltigesSetWirdAbgelehnt() {
        Spiel spiel = erstelleSpiel();
        Campuskarte k1 = new Campuskarte(null, Symbol.KAFFEE);
        Campuskarte k2 = new Campuskarte(null, Symbol.KAFFEE);
        Campuskarte k3 = new Campuskarte(null, Symbol.LAPTOP);
        for (Campuskarte k : List.of(k1, k2, k3)) {
            informatik.nimmKarte(k);
        }
        assertThrows(UngueltigerZugException.class, () -> spiel.tauscheKarten(List.of(k1, k2, k3)));
        assertEquals(3, informatik.getHandkarten().size()); // nichts weggenommen
    }

    @Test
    void fremdeKartenKannManNichtTauschen() {
        Spiel spiel = erstelleSpiel();
        List<Campuskarte> fremde = List.of(new Campuskarte(null, Symbol.KAFFEE),
                new Campuskarte(null, Symbol.LAPTOP), new Campuskarte(null, Symbol.SKRIPT));
        assertThrows(UngueltigerZugException.class, () -> spiel.tauscheKarten(fremde));
    }

    @Test
    void keineTauschpflichtBeiFuenfKarten() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        for (Symbol s : List.of(Symbol.KAFFEE, Symbol.LAPTOP, Symbol.SKRIPT, Symbol.KAFFEE, Symbol.LAPTOP)) {
            bwl.nimmKarte(new Campuskarte(null, s));
        }
        springeZumAngriff(spiel, raum("A1"));
        spiel.beendeZug();                          // jetzt ist BWL dran

        assertSame(bwl, spiel.getAktuellerFachbereich());
        assertEquals(5, bwl.getHandkarten().size()); // nichts automatisch getauscht
    }

    // ---------- Angriff ----------

    @Test
    void angriffNurAufNachbarraeume() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        assertThrows(UngueltigerZugException.class, () -> spiel.greifeAn(raum("A1"), raum("G")));
    }

    @Test
    void mitNurEinemStudierendenKannManNichtAngreifen() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1", "A2");
        springeZumAngriff(spiel, raum("A1"));
        raum("A2").setStudierende(1);
        assertThrows(UngueltigerZugException.class, () -> spiel.greifeAn(raum("A2"), raum("A6")));
    }

    @Test
    void angriffVorDemVerstaerkenIstNichtErlaubt() {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        raum("A1").setStudierende(5);
        assertThrows(UngueltigerZugException.class, () -> spiel.greifeAn(raum("A1"), raum("A2")));
    }

    @Test
    void nachDerEroberungZiehenStudierendeNach() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel(6, 6, 6, 1); // Angreifer 6,6,6 – Verteidiger 1
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        raum("A1").setStudierende(4);

        spiel.greifeAn(raum("A1"), raum("A2"));

        assertSame(informatik, raum("A2").getBesitzer());
        assertEquals(3, raum("A2").getStudierende()); // 3 Würfel -> 3 ziehen nach
        assertEquals(1, raum("A1").getStudierende()); // 1 bleibt zurück
    }

    @Test
    void nachDerEroberungKannManWeitereNachziehen() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel(6, 6, 6, 1);
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        raum("A1").setStudierende(8);

        spiel.greifeAn(raum("A1"), raum("A2"));     // 3 rücken automatisch nach: A1 = 5, A2 = 3
        assertTrue(spiel.kannNachruecken());
        assertEquals(4, spiel.getMaxNachruecken()); // 1 muss in A1 bleiben

        spiel.zieheNach(4);

        assertEquals(1, raum("A1").getStudierende());
        assertEquals(7, raum("A2").getStudierende());
        assertFalse(spiel.kannNachruecken());
    }

    @Test
    void nachrueckenNurDirektNachEinerEroberung() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        assertThrows(UngueltigerZugException.class, () -> spiel.zieheNach(1));
    }

    @Test
    void wenigerAlsVierStudierendeHeisstWenigerWuerfel() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel(6, 2, 5, 3); // Angreifer [6,2] gegen Verteidiger [5,3]
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        raum("A1").setStudierende(3);   // nur 2 Würfel erlaubt
        raum("A2").setStudierende(4);

        spiel.greifeAn(raum("A1"), raum("A2"));

        assertEquals(2, raum("A1").getStudierende()); // 2 gegen 3 verloren
        assertEquals(3, raum("A2").getStudierende()); // 6 gegen 5 gewonnen
    }

    @Test
    void letzterRaumErobertBeendetDasSpiel() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel(6, 6, 6, 1);
        verteile();
        for (Raum r : campus.getAlleRaeume()) {
            r.setBesitzer(informatik);
        }
        raum("G").setBesitzer(bwl);          // BWL hat nur noch G
        springeZumAngriff(spiel, raum("H"));
        raum("H").setStudierende(4);

        spiel.greifeAn(raum("H"), raum("G"));

        assertTrue(bwl.istAusgeschieden());
        assertTrue(spiel.istBeendet());
        assertSame(informatik, spiel.getSieger());
    }

    // ---------- Verschieben und Zugwechsel ----------

    @Test
    void verschiebenNurZwischenNachbarn() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1", "G");
        springeZumAngriff(spiel, raum("A1"));
        spiel.beendeAngriff();
        assertThrows(UngueltigerZugException.class, () -> spiel.verschiebe(raum("A1"), raum("G"), 1));
    }

    @Test
    void nachDemVerschiebenIstDerNaechsteDran() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1", "A2");
        springeZumAngriff(spiel, raum("A1"));
        raum("A1").setStudierende(5);
        spiel.beendeAngriff();

        spiel.verschiebe(raum("A1"), raum("A2"), 3);

        assertEquals(2, raum("A1").getStudierende());
        assertEquals(4, raum("A2").getStudierende());
        assertSame(bwl, spiel.getAktuellerFachbereich());
        assertEquals(Phase.VERSTAERKEN, spiel.getPhase());
    }

    @Test
    void zugBeendenErstNachDemVerstaerken() {
        Spiel spiel = erstelleSpiel();
        assertThrows(UngueltigerZugException.class, spiel::beendeZug);
    }

    @Test
    void karteNurNachEroberung() throws UngueltigerZugException {
        Spiel spiel = erstelleSpiel();
        verteile("A1");
        springeZumAngriff(spiel, raum("A1"));
        spiel.beendeZug();                          // nichts erobert
        assertTrue(informatik.getHandkarten().isEmpty());
    }

    // ---------- Missionen ----------

    @Test
    void gebaeudeMissionErfuelltWennBeideGruppenGehalten() {
        verteile("B1", "B2", "B3", "B4", "B5");
        Mission mission = new GebaeudeMission(campus.findeGebaeude(CampusFabrik.B_BOGEN),
                campus.findeGebaeude(CampusFabrik.NORDOST));
        assertFalse(mission.istErfuellt(informatik, campus));

        for (Raum r : campus.findeGebaeude(CampusFabrik.NORDOST).getRaeume()) {
            r.setBesitzer(informatik);
        }
        assertTrue(mission.istErfuellt(informatik, campus));
    }

    @Test
    void raumAnzahlMission() {
        verteile("A1", "A2", "A3");
        assertTrue(new RaumAnzahlMission(3).istErfuellt(informatik, campus));
        assertFalse(new RaumAnzahlMission(4).istErfuellt(informatik, campus));
    }
}
