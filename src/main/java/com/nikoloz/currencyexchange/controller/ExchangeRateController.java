package com.nikoloz.currencyexchange.controller;
import com.nikoloz.currencyexchange.entity.ExchangeRate;
import com.nikoloz.currencyexchange.service.ExchangeRateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.nikoloz.currencyexchange.dto.ExchangeRateRequest;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/exchange-rates")
public class ExchangeRateController {

    private final ExchangeRateService service;

    public ExchangeRateController(ExchangeRateService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExchangeRate> getAllRates() {
        return service.getAllRates();
    }

    @PostMapping
    public ExchangeRate create(@Valid @RequestBody ExchangeRateRequest request) {
        return service.createRate(request);
    }

    @PutMapping("/{id}")
    public ExchangeRate update(
            @PathVariable Long id,
            @Valid @RequestBody ExchangeRateRequest request
    ) {
        return service.updateRate(id, request);
    }

    @GetMapping("/{id}")
    public ExchangeRate getById(@PathVariable Long id) {
        return service.getRateById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRate(id);
    }

}