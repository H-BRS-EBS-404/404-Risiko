package campusrisiko.modell;

public interface SpielBeobachter {

    void spielGeaendert();

    void meldung(String text);

    void zugGewechselt(Fachbereich neuerFachbereich);

    void spielBeendet(Fachbereich sieger, String grund);
}
