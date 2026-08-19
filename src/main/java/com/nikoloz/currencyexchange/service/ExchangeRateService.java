package com.nikoloz.currencyexchange.service;

import com.nikoloz.currencyexchange.dto.ExchangeRateRequest;
import com.nikoloz.currencyexchange.entity.ExchangeRate;
import com.nikoloz.currencyexchange.repository.ExchangeRateRepository;
import org.springframework.stereotype.Service;
import com.nikoloz.currencyexchange.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class ExchangeRateService {

    private final ExchangeRateRepository repository;

    public ExchangeRateService(ExchangeRateRepository repository) {
        this.repository = repository;
    }

    public List<ExchangeRate> getAllRates() {
        return repository.findAll();
    }

    public ExchangeRate createRate(ExchangeRateRequest request) {

        ExchangeRate exchangeRate = new ExchangeRate();

        exchangeRate.setCurrency(request.getCurrency());
        exchangeRate.setBuyRate(request.getBuyRate());
        exchangeRate.setSellRate(request.getSellRate());

        return repository.save(exchangeRate);
    }

    public ExchangeRate updateRate(Long id, ExchangeRateRequest request) {

        ExchangeRate exchangeRate = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exchange rate not found"));

        exchangeRate.setCurrency(request.getCurrency());
        exchangeRate.setBuyRate(request.getBuyRate());
        exchangeRate.setSellRate(request.getSellRate());

        return repository.save(exchangeRate);
    }

    public ExchangeRate getRateById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exchange rate not found"));
    }

    public void deleteRate(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Exchange rate not found");
        }

        repository.deleteById(id);
    }
}