package com.nikoloz.currencyexchange.dto;

import java.math.BigDecimal;

public class ConversionResponse {

    private String from;
    private String to;
    private BigDecimal amount;
    private BigDecimal rate;
    private BigDecimal result;

    public ConversionResponse(
            String from,
            String to,
            BigDecimal amount,
            BigDecimal rate,
            BigDecimal result) {

        this.from = from;
        this.to = to;
        this.amount = amount;
        this.rate = rate;
        this.result = result;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public BigDecimal getResult() {
        return result;
    }
}