package Domain;

import java.time.LocalDate;

public class medlemsBetaling
{

    private betalingsForhold betalingsForhold;
    private LocalDate datoForBetaling;
    private AktivitetsType aktivitetsType;
    private double price;
    private SvømmeKlub svømmeKlub;


    public medlemsBetaling(betalingsForhold betalingsForhold, LocalDate datoForBetaling, AktivitetsType aktivitetsType, double price, SvømmeKlub svømmeKlub) {
        this.betalingsForhold = betalingsForhold;
        this.datoForBetaling = datoForBetaling;
        this.aktivitetsType = aktivitetsType;
        this.price = price;
        this.svømmeKlub = svømmeKlub;
    }

    public double totalIndkomst() {
        double totalPris = 0;
        double ungdommesPris = 0;
        double senioresPris = 0;
        double passivesPris = 0;
        double over60ÅrsPris = 0;
        ungdommesPris = ungdommesPris + ((svømmeKlub.getUngdomSvømmeres()).size() * 1000);
        senioresPris = senioresPris + (svømmeKlub.getSeniorSvømmeres()).size() * 1600;
        passivesPris = passivesPris + svømmeKlub.getPassives().size() * 500;
        over60ÅrsPris = over60ÅrsPris + svømmeKlub.getOver60Års().size() * 1200;
        totalPris = totalPris + ungdommesPris + senioresPris + passivesPris + over60ÅrsPris;
        return totalPris;
    }

    public betalingsForhold getBetalingsForhold() {
        return betalingsForhold;
    }

    public LocalDate getDatoForBetaling() {
        return datoForBetaling;
    }

    public AktivitetsType getAktivitetsType() {
        return aktivitetsType;
    }

    public double getPrice() {
        return price;
    }

    public SvømmeKlub getSvømmeKlub() {
        return svømmeKlub;
    }

}
