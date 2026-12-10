package campusrisiko.modell;

import java.util.ArrayDeque;
import java.util.Deque;

public class FesterWuerfel implements Wuerfel {

    private final Deque<Integer> werte = new ArrayDeque<>();

    public FesterWuerfel(int... werte) {
        for (int wert : werte) {
            this.werte.addLast(wert);
        }
    }

    @Override
    public int wuerfeln() {
        return werte.isEmpty() ? 1 : werte.removeFirst();
    }
}