package Domain;

public enum PaymentTerms {
    UNGDOMSSVØMMERE(1000),
    SENIORSVØMMERE(1600),
    PASSIVT(500),
    OVER60ÅR(1200);

    private int price;

    PaymentTerms(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
