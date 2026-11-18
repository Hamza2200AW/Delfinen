
package Domain;

public class Medlemsskab {

    private medlemsType medlemsType;
    private AktivitetsType aktivitetsType;
    private boolean paid;

    public Medlemsskab(medlemsType medlemsType,
                       AktivitetsType aktivitetsType) {

        this.medlemsType = medlemsType;
        this.aktivitetsType = aktivitetsType;
        this.paid = false;
    }

    public boolean isPaid() {
        return paid;
    }

    // TODO: Kontroller at passive medlemmer
    // ikke har en aktivitetstype

    // TODO: Beregn kontingent senere
}
