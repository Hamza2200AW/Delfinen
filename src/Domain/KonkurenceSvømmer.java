package Domain;

import java.time.LocalDate;

public class KonkurenceSvømmer {
    private String hold;
    private String træner;
    private SvømmeDisciplin svømmeDisciplin;

    public KonkurenceSvømmer(String hold, String træner, SvømmeDisciplin svømmeDisciplin) {
        this.hold = hold;
        this.træner = træner;
        this.svømmeDisciplin = svømmeDisciplin;
    }
}
