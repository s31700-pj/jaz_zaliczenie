package com.pjwstk.jaz_31700_nbp;

import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "query_logs")
public class CurrencyQuerryLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private double calculatedRate;
    private LocalDate queryDate;
    private LocalTime queryTime;

    public CurrencyQuerryLog() {}

    public CurrencyQuerryLog(String currency, LocalDate startDate, LocalDate endDate, double calculatedRate, LocalDate queryDate, LocalTime queryTime) {
        this.currency = currency;
        this.startDate = startDate;
        this.endDate = endDate;
        this.calculatedRate = calculatedRate;
        this.queryDate = queryDate;
        this.queryTime = queryTime;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public double getCalculatedRate() { return calculatedRate; }
    public void setCalculatedRate(double calculatedRate) { this.calculatedRate = calculatedRate; }
    public LocalDate getQueryDate() { return queryDate; }
    public void setQueryDate(LocalDate queryDate) { this.queryDate = queryDate; }
    public LocalTime getQueryTime() { return queryTime; }
    public void setQueryTime(LocalTime queryTime) { this.queryTime = queryTime; }
}