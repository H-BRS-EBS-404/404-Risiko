package campusrisiko.modell;

public class Campuskarte {

    private final Raum raum;
    private final Symbol symbol;

    public Campuskarte(Raum raum, Symbol symbol) {
        this.raum = raum;
        this.symbol = symbol;
    }

    public boolean istJoker() {
        // TODO C
        return false;
    }

    @Override
    public String toString() {
        // TODO C
        return "";
    }

    public Raum getRaum() {
        return raum;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
