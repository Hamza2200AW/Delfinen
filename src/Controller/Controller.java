
package Controller;

import Domain.ActivityType;
import Domain.Medlem;
import Domain.SvømmeKlub;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {

    private SvømmeKlub svømmeKlub;

    public Controller() {
        svømmeKlub = new SvømmeKlub();
    }

    public ArrayList<Medlem> getMedlemmer() {
        return svømmeKlub.getMedlemmer();
    }

    public void addMedlem(String name, String address, LocalDate birthdate, ActivityType activityType, LocalDate registrationDato){
        svømmeKlub.addMedlem(name, address,birthdate, activityType, registrationDato);
    }
    public void removeMedlem(String name, String address, LocalDate birthdate, ActivityType activityType, LocalDate registrationDato){
        svømmeKlub.addMedlem(name, address,birthdate, activityType, registrationDato);
    }

}
