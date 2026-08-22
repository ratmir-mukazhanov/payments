package com.flowpay.flowpay_api.dto.flutterwave;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FlutterwaveRateRequest {

    @JsonProperty("source")
    private CurrencyInfo source;

    @JsonProperty("destination")
    private CurrencyInfo destination;

    public FlutterwaveRateRequest(String sourceCurrency, BigDecimal sourceAmount, String destCurrency) {
        this.source = new CurrencyInfo(sourceCurrency, sourceAmount);
        this.destination = new CurrencyInfo(destCurrency, null);
    }

    // Getters
    public CurrencyInfo getSource() { return source; }
    public CurrencyInfo getDestination() { return destination; }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class CurrencyInfo {
        @JsonProperty("currency")
        private String currency;

        // By explicitly placing the annotation directly on the field,
        // Jackson is forced to obey it, even inside nested objects.
        @JsonInclude(JsonInclude.Include.NON_NULL)
        @JsonProperty("amount")
        private BigDecimal amount;

        public CurrencyInfo(String currency, BigDecimal amount) {
            this.currency = currency;
            this.amount = amount;
        }

        public String getCurrency() { return currency; }
        public BigDecimal getAmount() { return amount; }
    }
}
