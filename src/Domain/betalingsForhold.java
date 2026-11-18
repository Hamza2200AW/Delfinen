package Domain;

public enum betalingsForhold {
    UNGDOMSSVØMMERE(1000),
    SENIORSVØMMERE(1600),
    PASSIVT(500),
    OVER60ÅR(1200);

    private int pris;

    betalingsForhold(int pris) {
        this.pris = pris;
    }

    public int getPris() {
        return pris;
    }
}
