package campusrisiko.gui;

import campusrisiko.modell.Campuskarte;
import campusrisiko.modell.Fachbereich;
import campusrisiko.modell.Phase;
import campusrisiko.modell.Raum;
import campusrisiko.modell.Spiel;
import campusrisiko.modell.SpielBeobachter;
import campusrisiko.modell.UngueltigerZugException;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.util.ArrayList;
import java.util.List;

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
        btnTauschen.addActionListener(e -> {
            try {
                tauscheMitDialog();
            } catch (UngueltigerZugException exception) {
                txtFehler.setText(exception.getMessage());
            }
        });
        btnGeheim.addActionListener(e -> zeigeGeheimeInfos());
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
        Fachbereich aktuell = spiel.getAktuellerFachbereich();
        List<Campuskarte> hand = aktuell.getHandkarten();
        if (hand.isEmpty()) {
            throw new UngueltigerZugException("Die Hand enthält keine Karten");
        }

        JCheckBox[] auswahl = new JCheckBox[hand.size()];
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(hand.size(), 1));
        for (int i = 0; i < hand.size(); i++) {
            auswahl[i] = new JCheckBox(hand.get(i).toString());
            panel.add(auswahl[i]);
        }

        int bestaetigt = JOptionPane.showConfirmDialog(this, panel,
                "Karten tauschen", JOptionPane.OK_CANCEL_OPTION);
        if (bestaetigt != JOptionPane.OK_OPTION) {
            return;
        }

        List<Campuskarte> ausgewaehlt = new ArrayList<>();
        for (int i = 0; i < auswahl.length; i++) {
            if (auswahl[i].isSelected()) {
                ausgewaehlt.add(hand.get(i));
            }
        }
        spiel.tauscheKarten(ausgewaehlt);
    }

    private void zeigeGeheimeInfos() {
        Fachbereich aktuell = spiel.getAktuellerFachbereich();
        String text = "Handkarten: " + aktuell.getHandkarten()
                + "\nMission: " + aktuell.getMission();
        JOptionPane.showMessageDialog(this, text, "Meine Karten & Mission",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void zeigeSpielende(Fachbereich sieger, String grund) {
        JOptionPane.showMessageDialog(this,
                "Gewinner: " + sieger + "\nGrund: " + grund,
                "Spiel beendet", JOptionPane.INFORMATION_MESSAGE);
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
