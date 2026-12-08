package campusrisiko.modell;

import java.util.ArrayDeque;
import java.util.Deque;

public class FesterWuerfel implements Wuerfel {

    private final Deque<Integer> werte = new ArrayDeque<>();

    public FesterWuerfel(int... werte) {
        // TODO B
    }

    @Override
    public int wuerfeln() {
        // TODO B
        return 1;
    }
}
