package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Spiel {

    public static final int MAX_RUNDEN = 15;
    private static final int MIN_VERSTAERKUNG = 3;

    private final Campus campus;
    private final List<Fachbereich> fachbereiche;
    private final Kartenstapel kartenstapel;
    private final Kampf kampf;
    private final Random zufall;
    private final List<SpielBeobachter> beobachter = new ArrayList<>();

    private int aktuellerIndex = 0;
    private int runde = 1;
    private Phase phase;
    private int verbleibendeVerstaerkung;
    private boolean hatInDiesemZugErobert;
    private Raum eroberungVon;
    private Raum eroberungNach;
    private boolean beendet;
    private Fachbereich sieger;

    public Spiel(Campus campus, List<Mission> missionen, List<Fachbereich> fachbereiche,
                 Wuerfel wuerfel, Random zufall) {
        // TODO A: Anzahl Fachbereiche und Missionen prüfen
        this.campus = campus;
        this.fachbereiche = new ArrayList<>(fachbereiche);
        this.kampf = new Kampf(wuerfel);
        this.zufall = zufall;
        this.kartenstapel = new Kartenstapel(campus.getAlleRaeume(), zufall);

        verteileRaeume();
        verteileStartStudierende();
        verteileMissionen(missionen);
        beginneZug();
    }

    // Aufbau und Verstärken

    private void verteileRaeume() {
        // TODO A
    }

    private void verteileStartStudierende() {
        // TODO A
    }

    private int startStudierendeProFachbereich() {
        // TODO A
        return 0;
    }

    public int berechneVerstaerkung(Fachbereich fachbereich) {
        // TODO A
        return 0;
    }

    public void setzeStudierende(Raum raum, int anzahl) throws UngueltigerZugException {
        // TODO A
    }

    private void beginneZug() {
        // TODO A
    }

    // Karten

    public void tauscheKarten(List<Campuskarte> auswahl) throws UngueltigerZugException {
        // TODO C
    }

    // Angreifen

    public KampfErgebnis greifeAn(Raum von, Raum nach) throws UngueltigerZugException {
        // TODO B
        return null;
    }

    public void blitzangriff(Raum von, Raum nach) throws UngueltigerZugException {
        // TODO B
    }

    private void erobere(Raum von, Raum nach, int nachruecken) {
        // TODO B
    }

    public boolean kannNachruecken() {
        // TODO B
        return false;
    }

    public int getMaxNachruecken() {
        // TODO B
        return 0;
    }

    public void zieheNach(int anzahl) throws UngueltigerZugException {
        // TODO B
    }

    private void vergissEroberung() {
        // TODO B
    }

    public void beendeAngriff() throws UngueltigerZugException {
        // TODO B
    }

    // Verschieben und Zugwechsel

    public void verschiebe(Raum von, Raum nach, int anzahl) throws UngueltigerZugException {
        // TODO B
    }

    public void beendeZug() throws UngueltigerZugException {
        // TODO B
    }

    private void naechsterFachbereich() {
        // TODO B
    }

    // Missionen und Spielende

    private void verteileMissionen(List<Mission> missionen) {
        // TODO C
    }

    private void gibKarteNachEroberung(Fachbereich fachbereich) {
        // TODO C
    }

    private void pruefeAusscheiden(Fachbereich verlierer, Fachbereich gewinner) {
        // TODO C
    }

    private void pruefeSieg() {
        // TODO C
    }

    private void pruefeRundenlimit() {
        // TODO C
    }

    private void beende(Fachbereich gewinner, String grund) {
        // TODO C
    }

    // Hilfsmethoden

    private void pruefeLaeuft() throws UngueltigerZugException {
        // TODO A
    }

    private void pruefePhase(Phase erwartet) throws UngueltigerZugException {
        // TODO A
    }

    public void fuegeBeobachterHinzu(SpielBeobachter neuerBeobachter) {
        beobachter.add(neuerBeobachter);
    }

    private void benachrichtigeAenderung() {
        // TODO A
    }

    private void benachrichtigeZugwechsel(Fachbereich fachbereich) {
        // TODO A
    }

    private void melde(String text) {
        // TODO A
    }

    // Getter

    public Fachbereich getAktuellerFachbereich() {
        return fachbereiche.get(aktuellerIndex);
    }

    public List<Fachbereich> getFachbereiche() {
        return Collections.unmodifiableList(fachbereiche);
    }

    public Campus getCampus() {
        return campus;
    }

    public Phase getPhase() {
        return phase;
    }

    public int getVerbleibendeVerstaerkung() {
        return verbleibendeVerstaerkung;
    }

    public int getRunde() {
        return runde;
    }

    public boolean istBeendet() {
        return beendet;
    }

    public Fachbereich getSieger() {
        return sieger;
    }

    public int getKartenImStapel() {
        return kartenstapel.getAnzahl();
    }
}
