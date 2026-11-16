
package Domain;

public class Medlemsskab {

    private medlemsType medlemsType;
    private aktivitetsType aktivitetsType;
    private boolean paid;

    public Medlemsskab(medlemsType medlemsType,
                       aktivitetsType aktivitetsType) {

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
