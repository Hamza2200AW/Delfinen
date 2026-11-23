
package Domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class SvømmeKlub {

    private ArrayList<Medlem> medlemmer;
    private int nextMemberId;

    public SvømmeKlub() {
        medlemmer = new ArrayList<>();
        nextMemberId = 1;
    }

    public void addMedlem(String name, String address,LocalDate birthdate, ActivityType activityType, LocalDate registrationDato) {
        Medlem medlem = new Medlem(name, address,nextMemberId,birthdate, activityType, registrationDato);
        medlemmer.add(medlem);
        nextMemberId++;
    }

    public boolean removeMedlem(int membershipNumber){
        for (Medlem medlem : medlemmer){
            if (medlem.getMembershipNumber()==membershipNumber){
                medlemmer.remove(medlem);
                return true;
            }
        }
        return false;
    }



    public ArrayList<Medlem> getMedlems() {
        return medlemmer;
    }

    public ArrayList<Medlem> getUngdomSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType()== ActivityType.AKTIV && medlem.age() < 18) {
                list.add(medlem);
            }
        }
        return list;
    }

    private ArrayList<Medlem> getAktive() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType()== ActivityType.AKTIV){
                list.add(medlem);
            }
        }
        return list;
    }

    public ArrayList<Medlem> getPassives() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType()== ActivityType.PASSIVE){
                list.add(medlem);
            }
        }

        return list;
    }

    public ArrayList<Medlem> getSeniorSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType()== ActivityType.AKTIV && medlem.age() >= 18&&medlem.age()<60) {
                list.add(medlem);
            }
        }
        return list;

    }

    public ArrayList<Medlem> getOver60Års() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType()== ActivityType.AKTIV && medlem.age() >= 60) {
                list.add(medlem);
            }
        }
        return list;

    }

    public ArrayList<Medlem> getMedlemmer() {
        return medlemmer;
    }




    public Medlem findMedlemById(int memberId) {
        // TODO: Find medlem via medlemsnummer
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Sørg for unikke medlemsnumre
}
