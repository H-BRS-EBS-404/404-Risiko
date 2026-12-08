package campusrisiko.gui;

import campusrisiko.modell.Campus;
import campusrisiko.modell.Raum;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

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
        // TODO A
    }

    private BufferedImage ladeBild(String pfad) {
        // TODO A
        return null;
    }

    public void setMarkierung(Raum start, Raum ziel) {
        // TODO A
    }

    public void aktualisiere() {
        // TODO A
    }

    @Override
    protected void paintComponent(Graphics grafik) {
        super.paintComponent(grafik);
        // TODO A
    }
}
