package br.com.infnet;

public enum CustomerType {
    REGULAR(0.10),
    PREMIUM(0.15),
    UNKNOWN(0.0);

    private final double discount;

    CustomerType(double discount) {
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }
}

