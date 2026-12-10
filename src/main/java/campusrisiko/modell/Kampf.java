package campusrisiko.modell;

import java.util.Arrays;

public class Kampf {

    private final Wuerfel wuerfel;

    public Kampf(Wuerfel wuerfel) {
        this.wuerfel = wuerfel;
    }

    public KampfErgebnis wuerfle(int anzahlAngreifer, int anzahlVerteidiger) {
        int[] wuerfeAngreifer = wirf(anzahlAngreifer);
        int[] wuerfeVerteidiger = wirf(anzahlVerteidiger);

        sortiereAbsteigend(wuerfeAngreifer);
        sortiereAbsteigend(wuerfeVerteidiger);

        int vergleiche = Math.min(wuerfeAngreifer.length, wuerfeVerteidiger.length);
        int verlusteAngreifer = 0;
        int verlusteVerteidiger = 0;

        for (int i = 0; i < vergleiche; i++) {
            if (wuerfeAngreifer[i] > wuerfeVerteidiger[i]) {
                verlusteVerteidiger++;
            } else {
                verlusteAngreifer++;
            }
        }

        return new KampfErgebnis(wuerfeAngreifer, wuerfeVerteidiger,
                verlusteAngreifer, verlusteVerteidiger);
    }

    private int[] wirf(int anzahl) {
        int[] ergebnis = new int[anzahl];
        for (int i = 0; i < anzahl; i++) {
            ergebnis[i] = wuerfel.wuerfeln();
        }
        return ergebnis;
    }

    private void sortiereAbsteigend(int[] werte) {
        Arrays.sort(werte);
        for (int i = 0; i < werte.length / 2; i++) {
            int temp = werte[i];
            werte[i] = werte[werte.length - 1 - i];
            werte[werte.length - 1 - i] = temp;
        }
    }
}