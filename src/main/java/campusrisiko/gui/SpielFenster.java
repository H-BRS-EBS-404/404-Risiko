package campusrisiko.gui;

import campusrisiko.modell.Campuskarte;
import campusrisiko.modell.Fachbereich;
import campusrisiko.modell.Phase;
import campusrisiko.modell.Raum;
import campusrisiko.modell.Spiel;
import campusrisiko.modell.SpielBeobachter;
import campusrisiko.modell.UngueltigerZugException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import java.util.ArrayList;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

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
        this.kartenPanel = new KartenPanel(spiel.getCampus(), this::raumGeklickt);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(kartenPanel, BorderLayout.CENTER);
        add(erstelleSeitenleiste(), BorderLayout.EAST);

        verbindeVerstaerkenButtons();
        verbindeKampfButtons();
        verbindeKartenButtons();

        spiel.fuegeBeobachterHinzu(this);
        aktualisiere();
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }
    public void starte() {
        Fachbereich erster = spiel.getAktuellerFachbereich();
        meldung("Willkommen bei 404-Risiko! Jeder Fachbereich hat eine geheime Mission.");
        meldung("Runde 1: " + erster + " beginnt und hat "
                + spiel.getVerbleibendeVerstaerkung() + " neue Studierende.");
        SwingUtilities.invokeLater(() -> zeigeUebergabe(erster));
    }

    private JPanel erstelleSeitenleiste() {
        JPanel leiste = new JPanel(new BorderLayout(0, 8));
        leiste.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        leiste.setPreferredSize(new Dimension(290, 675));

        JPanel oben = new JPanel();
        oben.setLayout(new BoxLayout(oben, BoxLayout.Y_AXIS));

        lblFachbereich.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblRunde.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblPhase.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblVerstaerkung.setFont(new Font("SansSerif", Font.PLAIN, 14));
        richteTextfeldEin(txtHinweis, 4, new Color(0x333333));
        richteTextfeldEin(txtFehler, 3, new Color(0xB91C1C));

        fuegeEin(oben, lblFachbereich, 4);
        fuegeEin(oben, lblRunde, 2);
        fuegeEin(oben, lblPhase, 2);
        fuegeEin(oben, lblVerstaerkung, 8);
        fuegeEin(oben, txtHinweis, 6);

        JButton[] buttons = {btnTauschen, btnAlleSetzen, btnAngreifen, btnBlitz,
                btnAngriffBeenden, btnVerschieben, btnZugBeenden, btnGeheim};
        for (JButton button : buttons) {
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            fuegeEin(oben, button, 4);
        }
        fuegeEin(oben, txtFehler, 0);

        protokoll.setEditable(false);
        protokoll.setLineWrap(true);
        protokoll.setWrapStyleWord(true);
        protokoll.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(protokoll);
        scroll.setBorder(BorderFactory.createTitledBorder("Spielprotokoll"));

        leiste.add(oben, BorderLayout.NORTH);
        leiste.add(scroll, BorderLayout.CENTER);
        return leiste;
    }

    private void richteTextfeldEin(JTextArea feld, int zeilen, Color farbe) {
        feld.setRows(zeilen);
        feld.setLineWrap(true);
        feld.setWrapStyleWord(true);
        feld.setEditable(false);
        feld.setFocusable(false);
        feld.setOpaque(false);
        feld.setForeground(farbe);
        feld.setFont(new Font("SansSerif", Font.PLAIN, 13));
        feld.setMaximumSize(new Dimension(262, zeilen * 18));
    }

    private void fuegeEin(JPanel panel, JComponent teil, int abstandDanach) {
        teil.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(teil);
        panel.add(Box.createVerticalStrut(abstandDanach));
    }

    private void verbindeVerstaerkenButtons() {
        btnAlleSetzen.addActionListener(e -> fuehreAus(() -> {
            if (auswahlStart == null) {
                throw new UngueltigerZugException("Wähle zuerst einen eigenen Raum aus.");
            }
            spiel.setzeStudierende(auswahlStart, spiel.getVerbleibendeVerstaerkung());
        }));
    }

    private void verbindeKampfButtons() {
        btnAngreifen.addActionListener(e -> fuehreAus(() -> {
            pruefeAuswahl();
            spiel.greifeAn(auswahlStart, auswahlZiel);
            nachAngriff();
        }));

        btnBlitz.addActionListener(e -> fuehreAus(() -> {
            pruefeAuswahl();
            spiel.blitzangriff(auswahlStart, auswahlZiel);
            nachAngriff();
        }));

        btnAngriffBeenden.addActionListener(e -> fuehreAus(() -> {
            setzeAuswahl(null, null);
            spiel.beendeAngriff();
        }));

        btnVerschieben.addActionListener(e -> fuehreAus(this::verschiebeMitDialog));

        btnZugBeenden.addActionListener(e -> fuehreAus(() -> {
            setzeAuswahl(null, null);
            spiel.beendeZug();
        }));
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
        if (spiel.istBeendet()) {
            return;
        }
        Phase phase = spiel.getPhase();
        if (phase == Phase.VERSTAERKEN) {
            setzeAuswahl(raum, null);
            fuehreAus(() -> spiel.setzeStudierende(raum, 1));
        } else if (phase == Phase.ANGREIFEN) {
            waehleRaumBeimAngriff(raum);
        } else {
            waehleRaumBeimVerschieben(raum);
        }
    }

    private void waehleRaumBeimAngriff(Raum raum) {
        if (raum.getBesitzer() == spiel.getAktuellerFachbereich()) {
            setzeAuswahl(raum, null);
        } else if (auswahlStart != null && auswahlStart.istNachbarVon(raum)) {
            setzeAuswahl(auswahlStart, raum);
        }
    }

    private void waehleRaumBeimVerschieben(Raum raum) {
        if (raum.getBesitzer() != spiel.getAktuellerFachbereich()) {
            return;
        }
        if (auswahlStart == null || auswahlStart == raum || !auswahlStart.istNachbarVon(raum)) {
            setzeAuswahl(raum, null);
        } else {
            setzeAuswahl(auswahlStart, raum);
        }
    }

    private void pruefeAuswahl() throws UngueltigerZugException {
        if (auswahlStart == null || auswahlZiel == null) {
            throw new UngueltigerZugException("Bitte zuerst Start- und Zielraum auf der Karte auswählen.");
        }
    }

    private void nachAngriff() throws UngueltigerZugException {
        if (spiel.kannNachruecken()) {
            int max = spiel.getMaxNachruecken();
            String eingabe = JOptionPane.showInputDialog(
                    this,
                    "Wie viele zusätzliche Studierende sollen nachrücken? (0 bis " + max + ")",
                    "Nachrücken",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (eingabe != null && !eingabe.isBlank()) {
                try {
                    int anzahl = Integer.parseInt(eingabe.trim());
                    if (anzahl != 0) {
                        spiel.zieheNach(anzahl);
                    }
                } catch (NumberFormatException ex) {
                    throw new UngueltigerZugException("Bitte eine gültige Zahl eingeben.");
                }
            }
        }

        if (auswahlZiel != null && auswahlZiel.getBesitzer() == spiel.getAktuellerFachbereich()) {
            setzeAuswahl(auswahlZiel, null);
        }
    }

    private void verschiebeMitDialog() throws UngueltigerZugException {
        pruefeAuswahl();
        int max = auswahlStart.getStudierende() - 1;
        if (max < 1) {
            throw new UngueltigerZugException("Im ausgewählten Startraum stehen zu wenige Studierende.");
        }

        String eingabe = JOptionPane.showInputDialog(
                this,
                "Wie viele Studierende von " + auswahlStart + " nach " + auswahlZiel + " verschieben? (1 bis " + max + ")",
                "Studierende verschieben",
                JOptionPane.QUESTION_MESSAGE
        );
        if (eingabe == null || eingabe.isBlank()) {
            return;
        }

        try {
            int anzahl = Integer.parseInt(eingabe.trim());
            spiel.verschiebe(auswahlStart, auswahlZiel, anzahl);
            setzeAuswahl(null, null);
        } catch (NumberFormatException ex) {
            throw new UngueltigerZugException("Bitte eine gültige Zahl eingeben.");
        }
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
        try {
            txtFehler.setText("");
            aktion.ausfuehren();
        } catch (UngueltigerZugException ex) {
            txtFehler.setText(ex.getMessage());
        }
        aktualisiere();
    }

    private void setzeAuswahl(Raum start, Raum ziel) {
        auswahlStart = start;
        auswahlZiel = ziel;
        kartenPanel.setMarkierung(start, ziel);
    }

    private void aktualisiere() {
        Fachbereich f = spiel.getAktuellerFachbereich();
        Phase phase = spiel.getPhase();
        boolean laeuft = !spiel.istBeendet();

        lblFachbereich.setText(f.getName());
        lblFachbereich.setForeground(f.getFarbe());
        lblRunde.setText("Runde " + spiel.getRunde() + " von " + Spiel.MAX_RUNDEN);
        lblPhase.setText("Phase: " + phase.getAnzeigename());
        if (phase == Phase.VERSTAERKEN) {
            lblVerstaerkung.setText("Noch zu verteilen: " + spiel.getVerbleibendeVerstaerkung());
        } else {
            lblVerstaerkung.setText("Handkarten: " + f.getHandkarten().size());
        }
        txtHinweis.setText(hinweisFuer(phase));

        btnTauschen.setEnabled(laeuft && phase == Phase.VERSTAERKEN);
        btnAlleSetzen.setEnabled(laeuft && phase == Phase.VERSTAERKEN);
        btnAngreifen.setEnabled(laeuft && phase == Phase.ANGREIFEN);
        btnBlitz.setEnabled(laeuft && phase == Phase.ANGREIFEN);
        btnAngriffBeenden.setEnabled(laeuft && phase == Phase.ANGREIFEN);
        btnVerschieben.setEnabled(laeuft && phase == Phase.VERSCHIEBEN);
        btnZugBeenden.setEnabled(laeuft && phase != Phase.VERSTAERKEN);
        btnGeheim.setEnabled(laeuft);

        kartenPanel.aktualisiere();
    }

    private String hinweisFuer(Phase phase) {
        if (spiel.istBeendet()) {
            return "Das Spiel ist vorbei.";
        }
        if (phase == Phase.VERSTAERKEN) {
            return "Klicke auf eigene Räume, um je 1 Studierenden zu setzen "
                    + "(oder Raum anklicken und \"Alle hier setzen\").";
        } else if (phase == Phase.ANGREIFEN) {
            return "1. Eigenen Raum anklicken (gelb, mind. 2 Studierende)\n"
                    + "2. Gegnerischen Nachbarraum anklicken (rot)\n"
                    + "3. Angreifen oder Blitzangriff";
        } else {
            return "Eigenen Start- und Zielraum (benachbart) anklicken, dann \"Verschieben\". "
                    + "Oder direkt \"Zug beenden\".";
        }
    }

    private void zeigeUebergabe(Fachbereich fachbereich) {
        JOptionPane.showMessageDialog(this,
                fachbereich.getName() + " ist dran.\n\nBitte gebt das Gerät weiter.\n"
                        + "Karten und Mission sind geheim, die anderen schauen weg.",
                "Spielerwechsel", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void spielGeaendert() {
        aktualisiere();
    }

    @Override
    public void meldung(String text) {
        protokoll.append(text + "\n");
        protokoll.setCaretPosition(protokoll.getDocument().getLength());
    }

    @Override
    public void zugGewechselt(Fachbereich neuerFachbereich) {
        setzeAuswahl(null, null);
        SwingUtilities.invokeLater(() -> zeigeUebergabe(neuerFachbereich));
    }

    @Override
    public void spielBeendet(Fachbereich sieger, String grund) {
        aktualisiere();
        SwingUtilities.invokeLater(() -> zeigeSpielende(sieger, grund));
    }
}
