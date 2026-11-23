package Domain;

import java.time.LocalDate;

public class SvømmeResultat {
    private Medlem medlem;
    private SvømmeDisciplin svømmeDisciplin;
    private LocalDate dato;
    private double time;

    public SvømmeResultat(Medlem medlem, SvømmeDisciplin svømmeDisciplin, LocalDate dato, double time) {
        this.medlem = medlem;
        this.svømmeDisciplin = svømmeDisciplin;
        this.dato = dato;
        this.time = time;
    }

    public Medlem getMedlem() {
        return medlem;
    }

    public SvømmeDisciplin getSvømmeDisciplin() {
        return svømmeDisciplin;
    }

    public LocalDate getDato() {
        return dato;
    }

    public double getTime() {
        return time;
    }
}
