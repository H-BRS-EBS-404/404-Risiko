package campusrisiko.modell;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KartentauschTest {

    private static Campuskarte karte(Symbol symbol) {
        return new Campuskarte(null, symbol);
    }

    @Test
    void dreiGleicheBringenDenWertDesSymbols() {
        assertEquals(4, Kartentausch.wertDesSets(List.of(
                karte(Symbol.KAFFEE), karte(Symbol.KAFFEE), karte(Symbol.KAFFEE))));
        assertEquals(8, Kartentausch.wertDesSets(List.of(
                karte(Symbol.SKRIPT), karte(Symbol.SKRIPT), karte(Symbol.SKRIPT))));
    }

    @Test
    void dreiVerschiedeneBringenZehn() {
        assertEquals(10, Kartentausch.wertDesSets(List.of(
                karte(Symbol.KAFFEE), karte(Symbol.LAPTOP), karte(Symbol.SKRIPT))));
    }

    @Test
    void semesterticketErsetztEinFehlendesSymbol() {
        assertEquals(6, Kartentausch.wertDesSets(List.of(
                karte(Symbol.LAPTOP), karte(Symbol.LAPTOP), karte(Symbol.SEMESTERTICKET))));
        assertEquals(10, Kartentausch.wertDesSets(List.of(
                karte(Symbol.KAFFEE), karte(Symbol.LAPTOP), karte(Symbol.SEMESTERTICKET))));
    }

    @Test
    void zweiGleicheUndEineAndereSindKeinSet() {
        assertEquals(0, Kartentausch.wertDesSets(List.of(
                karte(Symbol.KAFFEE), karte(Symbol.KAFFEE), karte(Symbol.LAPTOP))));
    }

    @Test
    void ausDerHandWirdDasWertvollsteSetGewaehlt() {
        List<Campuskarte> hand = List.of(
                karte(Symbol.KAFFEE), karte(Symbol.KAFFEE), karte(Symbol.KAFFEE),
                karte(Symbol.LAPTOP), karte(Symbol.SKRIPT));
        List<Campuskarte> set = Kartentausch.findeBestesSet(hand);
        assertEquals(10, Kartentausch.wertDesSets(set)); // Kaffee+Laptop+Skript ist mehr wert als 3x Kaffee
    }

    @Test
    void jokerWirdBeiGleichemWertNichtVerschwendet() {
        // Joker steht absichtlich vorne: früher wurde er dann mitgetauscht
        List<Campuskarte> hand = List.of(
                karte(Symbol.SEMESTERTICKET), karte(Symbol.KAFFEE), karte(Symbol.KAFFEE), karte(Symbol.KAFFEE));
        List<Campuskarte> set = Kartentausch.findeBestesSet(hand);
        assertEquals(4, Kartentausch.wertDesSets(set));
        for (Campuskarte k : set) {
            assertEquals(Symbol.KAFFEE, k.getSymbol());
        }
    }

    @Test
    void ohneSetBleibtDieListeLeer() {
        assertTrue(Kartentausch.findeBestesSet(List.of(karte(Symbol.KAFFEE), karte(Symbol.LAPTOP))).isEmpty());
    }
}
