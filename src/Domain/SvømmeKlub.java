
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

    public void addMedlem(String name, String adresse, int medlemNummer, LocalDate birthdate, AktivitetsType aktivitetsType,LocalDate indmeldelesesDato) {
        Medlem medlem = new Medlem(name, adresse, medlemNummer, birthdate, aktivitetsType , indmeldelesesDato);
        medlemmer.add(medlem);
    }

    public void removeMedlem(String name, String adresse, int medlemNummer, LocalDate birthdate, AktivitetsType aktivitetsType , LocalDate indmeldelesesDato) {
        Medlem medlem = new Medlem(name, adresse, medlemNummer, birthdate, aktivitetsType , indmeldelesesDato);
        medlemmer.remove(medlem);
    }

    public ArrayList<Medlem> getMedlems() {
        return medlemmer;
    }

    public ArrayList<Medlem> getUngdomSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getAktivitetsType()==AktivitetsType.AKTIV && medlem.age() < 18) {
                list.add(medlem);
            }
        }
        return list;
    }

    private ArrayList<Medlem> getAktive() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getAktivitetsType()==AktivitetsType.AKTIV){
                list.add(medlem);
            }
        }
        return list;
    }

    public ArrayList<Medlem> getPassives() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getAktivitetsType()==AktivitetsType.PASSIVE){
                list.add(medlem);
            }
        }

        return list;
    }

    public ArrayList<Medlem> getSeniorSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getAktivitetsType()==AktivitetsType.AKTIV && medlem.age() >= 18&&medlem.age()<60) {
                list.add(medlem);
            }
        }
        return list;

    }

    public ArrayList<Medlem> getOver60Års() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getAktivitetsType()==AktivitetsType.AKTIV && medlem.age() >= 60) {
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
