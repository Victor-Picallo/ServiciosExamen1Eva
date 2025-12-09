package ejercicio3a;

import java.io.Serializable;

public class Casa implements Serializable {
    private int nHabitaciones;
    private int nBanos;
    private boolean tTrastero;

    public Casa(int nHabitaciones, int nBanos, boolean tTrastero) {
        this.nHabitaciones = nHabitaciones;
        this.nBanos = nBanos;
        this.tTrastero = tTrastero;
    }

    public int getnHabitaciones() {
        return nHabitaciones;
    }

    public int getnBanos() {
        return nBanos;
    }

    public boolean istTrastero() {
        return tTrastero;
    }

    

}
