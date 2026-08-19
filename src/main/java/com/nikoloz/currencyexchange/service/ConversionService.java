package com.nikoloz.currencyexchange.service;

import com.nikoloz.currencyexchange.dto.ConversionRequest;
import com.nikoloz.currencyexchange.dto.ConversionResponse;
import com.nikoloz.currencyexchange.entity.ExchangeRate;
import com.nikoloz.currencyexchange.repository.ExchangeRateRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ConversionService {

    private final ExchangeRateRepository exchangeRateRepository;

    public ConversionService(ExchangeRateRepository exchangeRateRepository) {
        this.exchangeRateRepository = exchangeRateRepository;
    }

    public ConversionResponse convert(ConversionRequest request) {

        String from = request.getFrom().toUpperCase();
        String to = request.getTo().toUpperCase();

        BigDecimal amount = request.getAmount();

        ExchangeRate fromRate = exchangeRateRepository
                .findByCurrency(from)
                .orElseThrow(() ->
                        new RuntimeException("Currency not found: " + from));

        ExchangeRate toRate = exchangeRateRepository
                .findByCurrency(to)
                .orElseThrow(() ->
                        new RuntimeException("Currency not found: " + to));

        BigDecimal fromSellRate = fromRate.getSellRate();
        BigDecimal toBuyRate = toRate.getBuyRate();

        BigDecimal rate = fromSellRate
                .divide(toBuyRate, 6, RoundingMode.HALF_UP);

        BigDecimal result = amount
                .multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        return new ConversionResponse(
                from,
                to,
                amount,
                rate,
                result
        );
    }
}