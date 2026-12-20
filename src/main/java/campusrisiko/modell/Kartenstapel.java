package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Kartenstapel {

    private final List<Campuskarte> karten = new ArrayList<>();
    private final Random zufall;

    public Kartenstapel() {
        this(new Random());
    }

    public Kartenstapel(Random zufall) {
        this.zufall = zufall;
    }

    public Kartenstapel(List<Campuskarte> startKarten) {
        this(new Random());
        if (startKarten != null) {
            this.karten.addAll(startKarten);
        }
    }

    public Kartenstapel(List<Raum> raeume, Random zufall) {
        this(zufall);
        if (raeume != null) {
            for (int i = 0; i < raeume.size(); i++) {
                Symbol symbol = switch (i % 4) {
                    case 0 -> Symbol.KAFFEE;
                    case 1 -> Symbol.LAPTOP;
                    case 2 -> Symbol.SKRIPT;
                    default -> Symbol.SEMESTERTICKET;
                };
                karten.add(new Campuskarte(raeume.get(i), symbol));
            }
        }
        mische();
    }

    public void mische() {
        Collections.shuffle(karten, zufall);
    }

    public Campuskarte ziehe() {
        if (karten.isEmpty()) {
            return null;
        }
        return karten.remove(0);
    }

    public void legeZurueck(Campuskarte karte) {
        if (karte != null) {
            karten.add(karte);
            mische();
        }
    }

    public void legeZurueck(List<Campuskarte> eingetauschteKarten) {
        if (eingetauschteKarten != null) {
            for (Campuskarte karte : eingetauschteKarten) {
                if (karte != null) {
                    karten.add(karte);
                }
            }
            mische();
        }
    }

    public boolean istLeer() {
        return karten.isEmpty();
    }

    public int getAnzahl() {
        return karten.size();
    }
}
