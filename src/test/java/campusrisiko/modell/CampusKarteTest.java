package campusrisiko.modell;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Prüft, ob die Campuskarte so aufgebaut ist, wie wir sie geplant haben. */
class CampusKarteTest {

    private final Campus campus = CampusFabrik.erstelleStandardCampus();

    private List<String> nachbarnVon(String raumName) {
        List<String> namen = new ArrayList<>();
        for (Raum nachbar : campus.findeRaum(raumName).getNachbarn()) {
            namen.add(nachbar.getName());
        }
        Collections.sort(namen);
        return namen;
    }

    @Test
    void zwanzigRaeumeInVierGruppenZuJeFuenf() {
        assertEquals(20, campus.getAlleRaeume().size());
        assertEquals(4, campus.getGebaeude().size());
        for (Gebaeude gebaeude : campus.getGebaeude()) {
            assertEquals(5, gebaeude.getRaeume().size(), gebaeude.getName());
        }
    }

    @Test
    void verbindungenGeltenInBeideRichtungen() {
        for (Raum raum : campus.getAlleRaeume()) {
            for (Raum nachbar : raum.getNachbarn()) {
                assertTrue(nachbar.istNachbarVon(raum), raum + " <-> " + nachbar);
            }
        }
    }

    @Test
    void jederRaumIstErreichbar() {
        // Breitensuche ab A1: am Ende müssen alle Räume besucht sein
        List<Raum> besucht = new ArrayList<>();
        List<Raum> warteschlange = new ArrayList<>();
        warteschlange.add(campus.findeRaum("A1"));
        while (!warteschlange.isEmpty()) {
            Raum raum = warteschlange.remove(0);
            if (besucht.contains(raum)) {
                continue;
            }
            besucht.add(raum);
            warteschlange.addAll(raum.getNachbarn());
        }
        assertEquals(campus.getAlleRaeume().size(), besucht.size());
    }

    @Test
    void brueckeVerbindetBundCnurUeberB1undC1a() {
        assertEquals(List.of("B2", "C1a"), nachbarnVon("B1"));
        assertFalse(campus.findeRaum("B2").istNachbarVon(campus.findeRaum("C1a")));
        assertFalse(campus.findeRaum("B1").istNachbarVon(campus.findeRaum("C1b")));
    }

    @Test
    void e3HatNachAussenNurA3() {
        assertEquals(List.of("A3", "E1", "E2"), nachbarnVon("E3"));
    }

    @Test
    void hVerbindetHintereingangUndHaupteingang() {
        assertEquals(List.of("B5", "C2a", "E1", "G"), nachbarnVon("H"));
        assertFalse(campus.findeRaum("A1").istNachbarVon(campus.findeRaum("H")));
    }

    @Test
    void sackgassen() {
        assertEquals(List.of("A2"), nachbarnVon("A4"));
        assertEquals(List.of("C2b"), nachbarnVon("F"));
    }
}
