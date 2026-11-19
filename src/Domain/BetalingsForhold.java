package Domain;

public enum BetalingsForhold {
    UNGDOMSSVØMMERE(1000),
    SENIORSVØMMERE(1600),
    PASSIVT(500),
    OVER60ÅR(1200);

    private int pris;

    BetalingsForhold(int pris) {
        this.pris = pris;
    }

    public int getPris() {
        return pris;
    }
}
