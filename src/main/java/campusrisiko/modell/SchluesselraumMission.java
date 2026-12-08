package campusrisiko.modell;

import java.util.ArrayList;
import java.util.List;

public class SchluesselraumMission extends Mission {

    private final List<Raum> raeume;

    public SchluesselraumMission(List<Raum> raeume) {
        this.raeume = new ArrayList<>(raeume);
    }

    @Override
    public String getBeschreibung() {
        // TODO C
        return "";
    }

    @Override
    public boolean istErfuellt(Fachbereich fachbereich, Campus campus) {
        // TODO C
        return false;
    }
}
