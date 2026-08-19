package com.nikoloz.currencyexchange.service;

import com.nikoloz.currencyexchange.dto.ExchangeRequest;
import com.nikoloz.currencyexchange.entity.ExchangeRate;
import com.nikoloz.currencyexchange.repository.ExchangeRateRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ExchangeService {

    private final ExchangeRateRepository repository;

    public ExchangeService(ExchangeRateRepository repository) {
        this.repository = repository;
    }

    public BigDecimal convert(ExchangeRequest request) {

        ExchangeRate fromRate = repository
                .findByCurrency(request.getFrom())
                .orElseThrow(() ->
                        new RuntimeException("Currency not found: " + request.getFrom()));

        ExchangeRate toRate = repository
                .findByCurrency(request.getTo())
                .orElseThrow(() ->
                        new RuntimeException("Currency not found: " + request.getTo()));

        BigDecimal amount = request.getAmount();

        BigDecimal rate = fromRate.getBuyRate()
                .divide(toRate.getBuyRate(), 10, RoundingMode.HALF_UP);

        return amount.multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);
    }
}