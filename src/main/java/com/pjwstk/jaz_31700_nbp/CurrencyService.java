package com.pjwstk.jaz_31700_nbp;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class CurrencyService {
    private final RestTemplate restTemplate;
    private final CurrencyQuerryLogRepository repository;

    public CurrencyService(RestTemplate restTemplate, CurrencyQuerryLogRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public double calculateAverageRate(String currency, LocalDate startDate, LocalDate endDate) {
        String url = String.format("http://api.nbp.pl/api/exchangerates/rates/A/%s/%s/%s/?format=json",
                currency, startDate, endDate);

        NbpResponse response = restTemplate.getForObject(url, NbpResponse.class);

        double sum = 0;
        int count = 0;

        if (response != null && response.getRates() != null) {
            for (Rate rate : response.getRates()) {
                sum += rate.getMid();
                count++;
            }
        }

        if (count == 0) {
            throw new IllegalArgumentException("Błąd - ilość rekordów wynosi 0. Nie można przejść dalej.");
        }

        double average = sum / count;

        CurrencyQuerryLog log = new CurrencyQuerryLog(currency, startDate, endDate, average, LocalDate.now(), LocalTime.now());
        repository.save(log);

        return average;
    }
}