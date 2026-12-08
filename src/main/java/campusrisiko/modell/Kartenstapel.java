package campusrisiko.modell;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class Kartenstapel {

    private final Deque<Campuskarte> karten = new ArrayDeque<>();

    public Kartenstapel(List<Raum> raeume, Random zufall) {
        // TODO C
    }

    public boolean istLeer() {
        // TODO C
        return true;
    }

    public Campuskarte ziehe() {
        // TODO C
        return null;
    }

    public void legeZurueck(List<Campuskarte> zurueck) {
        // TODO C
    }

    public int getAnzahl() {
        // TODO C
        return 0;
    }
}
