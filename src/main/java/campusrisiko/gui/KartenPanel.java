package campusrisiko.gui;

import campusrisiko.modell.Campus;
import campusrisiko.modell.Raum;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;

public class KartenPanel extends JPanel {

    private static final int BREITE = 820;
    private static final int HOEHE = 675;
    private static final int KNOPF_BREITE = 64;
    private static final int KNOPF_HOEHE = 30;
    private static final Color MARKIERUNG_START = new Color(0xF5C400);
    private static final Color MARKIERUNG_ZIEL = new Color(0xE11D48);

    private final Campus campus;
    private final Map<Raum, JButton> knoepfe = new HashMap<>();
    private BufferedImage hintergrund;
    private Raum markierterStart;
    private Raum markiertesZiel;

    public KartenPanel(Campus campus, Consumer<Raum> beiKlick) {
        this.campus = campus;
        this.hintergrund = ladeBild("/campus_hintergrund.png");
        setPreferredSize(new Dimension(BREITE, HOEHE));
        setLayout(null);

        for (Raum raum : campus.getAlleRaeume()) {
            JButton knopf = new JButton();
            knopf.setBounds(raum.getX() - KNOPF_BREITE / 2, raum.getY() - KNOPF_HOEHE / 2,
                    KNOPF_BREITE, KNOPF_HOEHE);
            knopf.setFont(new Font("SansSerif", Font.BOLD, 13));
            knopf.setForeground(Color.WHITE);
            knopf.setMargin(new Insets(0, 0, 0, 0));
            knopf.setFocusPainted(false);
            knopf.addActionListener(e -> beiKlick.accept(raum));
            add(knopf);
            knoepfe.put(raum, knopf);
        }
        aktualisiere();
    }


    private BufferedImage ladeBild(String pfad) {
        try (InputStream stream = getClass().getResourceAsStream(pfad)) {
            if (stream == null) {
                System.err.println("Bild nicht gefunden: " + pfad);
                return null;
            }
            return ImageIO.read(stream);
        } catch (IOException e) {
            System.err.println("Bild konnte nicht geladen werden: " + pfad);
            return null;
        }
    }

    public void setMarkierung(Raum start, Raum ziel) {
        this.markierterStart = start;
        this.markiertesZiel = ziel;
        aktualisiere();
    }

    public void aktualisiere() {
        for (Map.Entry<Raum, JButton> eintrag : knoepfe.entrySet()) {
            Raum raum = eintrag.getKey();
            JButton knopf = eintrag.getValue();

            knopf.setText(raum.getName() + "  " + raum.getStudierende());

            if (raum.getBesitzer() != null) {
                knopf.setBackground(raum.getBesitzer().getFarbe());
            } else {
                knopf.setBackground(Color.GRAY);
            }

            if (raum == markierterStart) {
                knopf.setBorder(BorderFactory.createLineBorder(MARKIERUNG_START, 4));
            } else if (raum == markiertesZiel) {
                knopf.setBorder(BorderFactory.createLineBorder(MARKIERUNG_ZIEL, 4));
            } else {
                knopf.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics grafik) {
        super.paintComponent(grafik);
        if (hintergrund != null) {
            grafik.drawImage(hintergrund, 0, 0, BREITE, HOEHE, null);
        }
    }
}
