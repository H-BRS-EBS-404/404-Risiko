package campusrisiko.modell;

import java.util.Random;

public class ZufallsWuerfel implements Wuerfel {

    private final Random zufall;

    public ZufallsWuerfel(Random zufall) {
        this.zufall = zufall;
    }

    @Override
    public int wuerfeln() {
        return zufall.nextInt(6) + 1;
    }
}