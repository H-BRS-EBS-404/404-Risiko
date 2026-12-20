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
        StringBuilder text = new StringBuilder("Halte ");
        for (int i = 0; i < raeume.size(); i++) {
            if (i > 0) {
                text.append(i == raeume.size() - 1 ? " und " : ", ");
            }
            text.append(raeume.get(i).getName());
        }
        return text.toString();
    }

    @Override
    public boolean istErfuellt(Fachbereich fachbereich, Campus campus) {
        if (fachbereich == null || raeume.isEmpty()) {
            return false;
        }
        for (Raum raum : raeume) {
            if (raum.getBesitzer() != fachbereich) {
                return false;
            }
        }
        return true;
    }
}
