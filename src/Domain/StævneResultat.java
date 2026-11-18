package Domain;

import java.time.LocalDate;

public class StævneResultat {
    private Medlem medlem;
    private SvømmeDisciplin svømmeDisciplin;
    private double svømmeTid;
    private int distance;
    private int placering;
    private LocalDate dato;
    private String stævneNavn;

    public StævneResultat(Medlem medlem, double svømmeTid, SvømmeDisciplin svømmeDisciplin, int distance, int placering, LocalDate dato, String stævneNavn) {
        this.medlem = medlem;
        this.svømmeTid = svømmeTid;
        this.svømmeDisciplin = svømmeDisciplin;
        this.distance = distance;
        this.placering = placering;
        this.dato = dato;
        this.stævneNavn = stævneNavn;
    }
}
