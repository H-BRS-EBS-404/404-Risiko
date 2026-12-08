package campusrisiko.modell;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests für Kampf (Person B). Erst grün, wenn Kampf und FesterWuerfel fertig sind. */
class KampfTest {

    @Test
    void beiGleichstandGewinntDerVerteidiger() {
        Kampf kampf = new Kampf(new FesterWuerfel(4, 4)); // Angreifer 4, Verteidiger 4
        KampfErgebnis ergebnis = kampf.wuerfle(1, 1);
        assertEquals(1, ergebnis.getVerlusteAngreifer());
        assertEquals(0, ergebnis.getVerlusteVerteidiger());
    }

    @Test
    void hoechsterGegenHoechstenZweiterGegenZweiten() {
        // Angreifer würfelt 3 und 6, Verteidiger 4 und 5 -> sortiert: [6,3] gegen [5,4]
        Kampf kampf = new Kampf(new FesterWuerfel(3, 6, 4, 5));
        KampfErgebnis ergebnis = kampf.wuerfle(2, 2);
        assertEquals(1, ergebnis.getVerlusteAngreifer());   // 3 gegen 4 verloren
        assertEquals(1, ergebnis.getVerlusteVerteidiger()); // 6 gegen 5 gewonnen
    }

    @Test
    void dreiAngreiferwuerfelGegenEinenVerteidigerwuerfel() {
        Kampf kampf = new Kampf(new FesterWuerfel(2, 6, 1, 5));
        KampfErgebnis ergebnis = kampf.wuerfle(3, 1);
        assertEquals(0, ergebnis.getVerlusteAngreifer());
        assertEquals(1, ergebnis.getVerlusteVerteidiger()); // nur ein Vergleich: 6 gegen 5
    }

    @Test
    void wuerfeWerdenAbsteigendSortiert() {
        Kampf kampf = new Kampf(new FesterWuerfel(2, 6, 4, 1, 3));
        KampfErgebnis ergebnis = kampf.wuerfle(3, 2);
        assertArrayEquals(new int[]{6, 4, 2}, ergebnis.getWuerfeAngreifer());
        assertArrayEquals(new int[]{3, 1}, ergebnis.getWuerfeVerteidiger());
    }

    @Test
    void festerWuerfelLiefertDieWerteDerReiheNach() {
        Wuerfel wuerfel = new FesterWuerfel(5, 2, 6);
        assertEquals(5, wuerfel.wuerfeln());
        assertEquals(2, wuerfel.wuerfeln());
        assertEquals(6, wuerfel.wuerfeln());
    }
}
