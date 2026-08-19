package com.nikoloz.currencyexchange.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;


public class ExchangeRateRequest {

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotNull(message = "Buy rate is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Buy rate must be greater than 0")
    private BigDecimal buyRate;

    @NotNull(message = "Sell rate is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Sell rate must be greater than 0")
    private BigDecimal sellRate;

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getBuyRate() {
        return buyRate;
    }

    public void setBuyRate(BigDecimal buyRate) {
        this.buyRate = buyRate;
    }

    public BigDecimal getSellRate() {
        return sellRate;
    }

    public void setSellRate(BigDecimal sellRate) {
        this.sellRate = sellRate;
    }


}