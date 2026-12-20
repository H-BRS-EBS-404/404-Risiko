package campusrisiko.modell;

public class Campuskarte {

    private final Raum raum;
    private final Symbol symbol;

    public Campuskarte(Raum raum, Symbol symbol) {
        this.raum = raum;
        this.symbol = symbol;
    }

    public Raum getRaum() {
        return raum;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public boolean istJoker() {
        return symbol == Symbol.SEMESTERTICKET;
    }

    @Override
    public String toString() {
        if (istJoker()) {
            return "Joker";
        }
        return raum + " (" + symbol + ")";
    }
}

