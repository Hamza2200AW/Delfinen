package Domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class medlemsBetaling {

    private PaymentTerms paymentTerms;
    private Medlem medlem;
    private LocalDate dateOfPayment;
    private ActivityType activityType;
    private boolean isPaid;
    private LocalDate paymentDeadline;
    private SvømmeKlub svømmeKlub;


    public medlemsBetaling(Medlem medlem, PaymentTerms paymentTerms, LocalDate dateOfPayment, ActivityType activityType, boolean isPaid, SvømmeKlub svømmeKlub) {
        this.paymentTerms = paymentTerms;
        this.dateOfPayment = dateOfPayment;
        this.activityType = activityType;
        this.isPaid = false;
        this.svømmeKlub = svømmeKlub;
        this.medlem = medlem;
        this.paymentDeadline = beregnBetalingsFrist(medlem.getRegistrationDato());

    }
    public LocalDate beregnBetalingsFrist(LocalDate registrationDato){
        return registrationDato.plusYears(1);
    }

    public double totalIndkomst() {
        double totalPris = 0;
        double ungdommesPris = 0;
        double senioresPris = 0;
        double passivesPris = 0;
        double over60ÅrsPris = 0;
        ungdommesPris = ungdommesPris + svømmeKlub.getUngdomSvømmeres().size() * PaymentTerms.UNGDOMSSVØMMERE.getPrice();
        senioresPris = senioresPris + (svømmeKlub.getSeniorSvømmeres()).size() * PaymentTerms.SENIORSVØMMERE.getPrice();
        passivesPris = passivesPris + svømmeKlub.getPassives().size() * PaymentTerms.PASSIVT.getPrice();
        over60ÅrsPris = over60ÅrsPris + svømmeKlub.getOver60Års().size() * PaymentTerms.OVER60ÅR.getPrice();
        totalPris = totalPris + ungdommesPris + senioresPris + passivesPris + over60ÅrsPris;
        return totalPris;
    }

    public PaymentTerms getPaymentTerms() {
        return paymentTerms;
    }

    public LocalDate getDateOfPayment() {
        return dateOfPayment;
    }

    public ActivityType getActivityType() {
        return activityType;
    }


    public SvømmeKlub getSvømmeKlub() {
        return svømmeKlub;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {

        isPaid = paid;
    }

    public boolean isNotPaid() {

        return !isPaid && LocalDate.now().isAfter(paymentDeadline);
    }

    public ArrayList<Medlem> getRestance() {
        ArrayList<Medlem> restance = new ArrayList<>();

        for (Medlem medlem : svømmeKlub.getMedlemmer()) {
            if (isNotPaid()) {

                restance.add(medlem);


            }
        }
        return restance;

    }

//Når årets kontingent ikke er registreret som betalt.
// Et nyt medlem står som ikke-betalt, indtil kassereren registrerer betalingen.
}
