package com.pjwstk.jaz_31700_nbp;

import com.pjwstk.jaz_31700_nbp.CurrencyService;
import com.pjwstk.jaz_31700_nbp.CurrencyQuerryLog;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/exchange")
public class CurrencyController {

    private final CurrencyService service;

    public CurrencyController(CurrencyService service) {
        this.service = service;
    }

    @GetMapping("/{currency}")
    public ResponseEntity<Double> getAverageRate(
            @PathVariable String currency,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        double average = service.calculateAverageRate(currency, startDate, endDate);
        return ResponseEntity.ok(average);
    }
}