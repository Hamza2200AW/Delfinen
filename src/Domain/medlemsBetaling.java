package Domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class medlemsBetaling {

    private BetalingsForhold betalingsForhold;
    private Medlem medlem;
    private LocalDate datoForBetaling;
    private AktivitetsType aktivitetsType;
    private boolean isBetalt;
    private LocalDate betalingsFrist;
    private SvømmeKlub svømmeKlub;


    public medlemsBetaling(Medlem medlem, BetalingsForhold betalingsForhold, LocalDate datoForBetaling, AktivitetsType aktivitetsType, boolean isBetalt, SvømmeKlub svømmeKlub) {
        this.betalingsForhold = betalingsForhold;
        this.datoForBetaling = datoForBetaling;
        this.aktivitetsType = aktivitetsType;
        this.isBetalt = false;
        this.svømmeKlub = svømmeKlub;
        this.medlem = medlem;
        this.betalingsFrist = beregnBetalingsFrist(medlem.getIndmeldelesesDato());

    }
    public LocalDate beregnBetalingsFrist(LocalDate indmeldelesesDato){
        return indmeldelesesDato.plusYears(1);
    }

    public double totalIndkomst() {
        double totalPris = 0;
        double ungdommesPris = 0;
        double senioresPris = 0;
        double passivesPris = 0;
        double over60ÅrsPris = 0;
        ungdommesPris = ungdommesPris + svømmeKlub.getUngdomSvømmeres().size() * BetalingsForhold.UNGDOMSSVØMMERE.getPris();
        senioresPris = senioresPris + (svømmeKlub.getSeniorSvømmeres()).size() * BetalingsForhold.SENIORSVØMMERE.getPris();
        passivesPris = passivesPris + svømmeKlub.getPassives().size() * BetalingsForhold.PASSIVT.getPris();
        over60ÅrsPris = over60ÅrsPris + svømmeKlub.getOver60Års().size() * BetalingsForhold.OVER60ÅR.getPris();
        totalPris = totalPris + ungdommesPris + senioresPris + passivesPris + over60ÅrsPris;
        return totalPris;
    }

    public BetalingsForhold getBetalingsForhold() {
        return betalingsForhold;
    }

    public LocalDate getDatoForBetaling() {
        return datoForBetaling;
    }

    public AktivitetsType getAktivitetsType() {
        return aktivitetsType;
    }


    public SvømmeKlub getSvømmeKlub() {
        return svømmeKlub;
    }

    public boolean isBetalt() {
        return isBetalt;
    }

    public void setBetalt(boolean betalt) {

        isBetalt = betalt;
    }

    public boolean isNotPaid() {

        return !isBetalt && LocalDate.now().isAfter(betalingsFrist);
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
