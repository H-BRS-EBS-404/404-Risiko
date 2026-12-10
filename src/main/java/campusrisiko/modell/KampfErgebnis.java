package campusrisiko.modell;

import java.util.Arrays;

public class KampfErgebnis {

    private final int[] wuerfeAngreifer;
    private final int[] wuerfeVerteidiger;
    private final int verlusteAngreifer;
    private final int verlusteVerteidiger;

    public KampfErgebnis(int[] wuerfeAngreifer, int[] wuerfeVerteidiger,
                         int verlusteAngreifer, int verlusteVerteidiger) {
        this.wuerfeAngreifer = wuerfeAngreifer.clone();
        this.wuerfeVerteidiger = wuerfeVerteidiger.clone();
        this.verlusteAngreifer = verlusteAngreifer;
        this.verlusteVerteidiger = verlusteVerteidiger;
    }

    public String getBeschreibung() {
        return "Angreifer " + Arrays.toString(wuerfeAngreifer)
                + " vs. Verteidiger " + Arrays.toString(wuerfeVerteidiger)
                + " -> Verluste: Angreifer -" + verlusteAngreifer
                + ", Verteidiger -" + verlusteVerteidiger;
    }

    public int getVerlusteAngreifer() {
        return verlusteAngreifer;
    }

    public int getVerlusteVerteidiger() {
        return verlusteVerteidiger;
    }

    public int[] getWuerfeAngreifer() {
        return wuerfeAngreifer.clone();
    }

    public int[] getWuerfeVerteidiger() {
        return wuerfeVerteidiger.clone();
    }
}