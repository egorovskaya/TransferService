package ru.netology.TransferService;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Amount {
    @NotNull
    @Min(1)
    private double value;
    private String currency;

    public Amount(double value, String currency) {
        this.value = value;
        this.currency = currency;
    }

    public double getValue() {
        return value;
    }

    public String getCurrency() {
        return currency;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
