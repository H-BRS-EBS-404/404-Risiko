package campusrisiko.modell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class Kartentausch {

    public static int wertDesSets(List<Campuskarte> set) {
        if (set == null || set.size() != 3) {
            return 0;
        }

        int jokerAnzahl = 0;
        List<Symbol> normaleSymbole = new ArrayList<>();

        for (Campuskarte karte : set) {
            if (karte == null) {
                return 0;
            }
            if (karte.istJoker()) {
                jokerAnzahl++;
            } else {
                normaleSymbole.add(karte.getSymbol());
            }
        }

        // Alle Nicht-Joker-Karten haben dasselbe Symbol -> 3 Gleiche
        Set<Symbol> verschiedene = EnumSet.noneOf(Symbol.class);
        verschiedene.addAll(normaleSymbole);

        // 3 verschiedene Symbole (mit Jokern aufgefüllt) -> höchster Wert (z. B. 10)
        if (verschiedene.size() + jokerAnzahl == 3 && verschiedene.size() >= 2) {
            return 10;
        }

        // 3 gleiche Symbole (mit Jokern aufgefüllt)
        if (verschiedene.size() <= 1) {
            if (verschiedene.isEmpty()) {
                return 10; // 3 Joker
            }
            Symbol s = verschiedene.iterator().next();
            return switch (s) {
                case KAFFEE -> 4;
                case LAPTOP -> 6;
                case SKRIPT -> 8;
                case SEMESTERTICKET -> 10;
                default -> 6;
            };
        }

        return 0;
    }

    public static List<Campuskarte> findeBestesSet(List<Campuskarte> handkarten) {
        if (handkarten == null || handkarten.size() < 3) {
            return Collections.emptyList();
        }

        List<Campuskarte> bestesSet = new ArrayList<>();
        int besterWert = 0;
        int wenigsteJoker = Integer.MAX_VALUE;

        int n = handkarten.size();
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    List<Campuskarte> kandidat = List.of(
                            handkarten.get(i),
                            handkarten.get(j),
                            handkarten.get(k)
                    );
                    int wert = wertDesSets(kandidat);
                    if (wert <= 0) {
                        continue;
                    }

                    int joker = 0;
                    for (Campuskarte c : kandidat) {
                        if (c.istJoker()) {
                            joker++;
                        }
                    }

                    // Höherer Wert gewinnt; bei gleichem Wert gewinnt das Set mit WENIGER Jokern
                    if (wert > besterWert || (wert == besterWert && joker < wenigsteJoker)) {
                        besterWert = wert;
                        wenigsteJoker = joker;
                        bestesSet = new ArrayList<>(kandidat);
                    }
                }
            }
        }

        return bestesSet;
    }
}
