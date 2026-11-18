
package Domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Medlem {

    private String name;
    private String adresse;
    private int medlemNummer;
    private LocalDate birthdate;
    private AktivitetsType aktivitetsType;

    public Medlem(String name, String adresse, int medlemNummer, LocalDate birthdate, AktivitetsType aktivitetsType) {
        this.name = name;
        this.adresse = adresse;
        this.medlemNummer = medlemNummer;
        this.birthdate = birthdate;
        this.aktivitetsType = aktivitetsType;
    }

    public int age() {

        int age;
        age = Period.between(birthdate,LocalDate.now()).getYears();
        return age;
    }


    public String getName() {
        return name;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getMedlemNummer() {
        return medlemNummer;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public AktivitetsType getAktivitetsType() {
        return aktivitetsType;
    }
}

