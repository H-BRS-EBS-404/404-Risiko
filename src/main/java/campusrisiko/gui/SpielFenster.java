package campusrisiko.gui;

import campusrisiko.modell.Fachbereich;
import campusrisiko.modell.Phase;
import campusrisiko.modell.Raum;
import campusrisiko.modell.Spiel;
import campusrisiko.modell.SpielBeobachter;
import campusrisiko.modell.UngueltigerZugException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class SpielFenster extends JFrame implements SpielBeobachter {

    private interface Spielaktion {
        void ausfuehren() throws UngueltigerZugException;
    }

    private final Spiel spiel;
    private KartenPanel kartenPanel;

    private final JLabel lblFachbereich = new JLabel();
    private final JLabel lblRunde = new JLabel();
    private final JLabel lblPhase = new JLabel();
    private final JLabel lblVerstaerkung = new JLabel();
    private final JTextArea txtHinweis = new JTextArea();
    private final JTextArea txtFehler = new JTextArea();
    private final JTextArea protokoll = new JTextArea();

    private final JButton btnTauschen = new JButton("Karten tauschen");
    private final JButton btnAlleSetzen = new JButton("Alle hier setzen");
    private final JButton btnAngreifen = new JButton("Angreifen (1x würfeln)");
    private final JButton btnBlitz = new JButton("Blitzangriff");
    private final JButton btnAngriffBeenden = new JButton("Angriff beenden");
    private final JButton btnVerschieben = new JButton("Verschieben");
    private final JButton btnZugBeenden = new JButton("Zug beenden");
    private final JButton btnGeheim = new JButton("Meine Karten & Mission");

    private Raum auswahlStart;
    private Raum auswahlZiel;

    public SpielFenster(Spiel spiel) {
        super("404-Risiko");
        this.spiel = spiel;
        // TODO A
    }

    public void starte() {
        // TODO A
    }

    private JPanel erstelleSeitenleiste() {
        // TODO A
        return new JPanel();
    }

    private void verbindeVerstaerkenButtons() {
        // TODO A
    }

    private void verbindeKampfButtons() {
        // TODO B
    }

    private void verbindeKartenButtons() {
        // TODO C
    }

    private void raumGeklickt(Raum raum) {
        // TODO A
    }

    private void waehleRaumBeimAngriff(Raum raum) {
        // TODO B
    }

    private void waehleRaumBeimVerschieben(Raum raum) {
        // TODO B
    }

    private void pruefeAuswahl() throws UngueltigerZugException {
        // TODO B
    }

    private void nachAngriff() throws UngueltigerZugException {
        // TODO B
    }

    private void verschiebeMitDialog() throws UngueltigerZugException {
        // TODO B
    }

    private void tauscheMitDialog() throws UngueltigerZugException {
        // TODO C
    }

    private void zeigeGeheimeInfos() {
        // TODO C
    }

    private void zeigeSpielende(Fachbereich sieger, String grund) {
        // TODO C
    }

    private void fuehreAus(Spielaktion aktion) {
        // TODO A
    }

    private void setzeAuswahl(Raum start, Raum ziel) {
        // TODO A
    }

    private void aktualisiere() {
        // TODO A
    }

    private String hinweisFuer(Phase phase) {
        // TODO A
        return "";
    }

    private void zeigeUebergabe(Fachbereich fachbereich) {
        // TODO A
    }

    @Override
    public void spielGeaendert() {
        // TODO A
    }

    @Override
    public void meldung(String text) {
        // TODO A
    }

    @Override
    public void zugGewechselt(Fachbereich neuerFachbereich) {
        // TODO A
    }

    @Override
    public void spielBeendet(Fachbereich sieger, String grund) {
        // TODO A
    }
}
