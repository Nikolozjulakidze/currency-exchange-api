package com.nikoloz.currencyexchange.controller;

import com.nikoloz.currencyexchange.dto.ConversionRequest;
import com.nikoloz.currencyexchange.dto.ConversionResponse;
import com.nikoloz.currencyexchange.service.ConversionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/convert")
public class ConversionController {

    private final ConversionService conversionService;

    public ConversionController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    @PostMapping
    public ConversionResponse convert(
            @Valid @RequestBody ConversionRequest request) {

        return conversionService.convert(request);
    }
}