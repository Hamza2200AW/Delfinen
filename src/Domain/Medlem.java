
package Domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class Medlem {

    private int memberId;
    private String name;
    private String adress;
    private Medlemsskab medlemsskab;
    private LocalDate birthDate;
    private ArrayList<svømmeDisciplin> disciplins;

    public Medlem(int memberId, String name, String adress,
                  LocalDate birthDate, Medlemsskab medlemsskab) {

        this.memberId = memberId;
        this.name = name;
        this.adress = adress;
        this.birthDate = birthDate;
        this.medlemsskab = medlemsskab;

        disciplins = new ArrayList<>();
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getAdress() {
        return adress;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        // TODO: Beregn alder fra birthDate
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isJunior() {
        // TODO: Undersøg om medlemmet er under 18 år
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Tilføj discipliner for konkurrencesvømmere
}
