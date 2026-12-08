package campusrisiko.modell;

import java.util.Random;

public class ZufallsWuerfel implements Wuerfel {

    private final Random zufall;

    public ZufallsWuerfel(Random zufall) {
        this.zufall = zufall;
    }

    @Override
    public int wuerfeln() {
        // TODO B
        return 1;
    }
}
