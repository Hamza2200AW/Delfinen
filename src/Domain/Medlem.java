
package Domain;

import java.time.LocalDate;
import java.time.Period;

public class Medlem {

    private String name;
    private String address;
    private int membershipNumber;
    private LocalDate birthdate;
    private ActivityType activityType;
    private LocalDate registrationDato;


    public Medlem(String name, String adresse, int membershipNumber, LocalDate birthdate, ActivityType activityType, LocalDate registrationDato) {
        this.name = name;
        this.address = adresse;
        this.membershipNumber = membershipNumber;
        this.birthdate = birthdate;
        this.activityType = activityType;
        this.registrationDato = registrationDato;
    }

    public Medlem(medlemsType medlemsType, ActivityType activityType, LocalDate now) {
    }

    public int age() {

        int age;
        age = Period.between(birthdate,LocalDate.now()).getYears();
        return age;
    }


    public String getName() {
        return name;
    }

    public LocalDate getRegistrationDato() {
        return registrationDato;
    }

    public String getAddress() {
        return address;
    }

    public int getMembershipNumber() {
        return membershipNumber;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public boolean isPaid() {
        return false;
    }
}

