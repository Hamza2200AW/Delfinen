
package Domain;

import java.util.ArrayList;

public class SvømmeKlub {

    private ArrayList<Medlem> medlemmer;
    private int nextMemberId;

    public SvømmeKlub() {
        medlemmer = new ArrayList<>();
        nextMemberId = 1;
    }

    public ArrayList<Medlem> getMedlemmer() {
        return medlemmer;
    }

    public void addMedlem(Medlem medlem) {
        // TODO: Tilføj medlem til listen
    }

    public Medlem findMedlemById(int memberId) {
        // TODO: Find medlem via medlemsnummer
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Sørg for unikke medlemsnumre
}
