package com.flowpay.flowpay_api.dto.flutterwave;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record FlutterwaveRateResponse(
        @JsonProperty("status") String status,
        @JsonProperty("message") String message,
        @JsonProperty("data") RateData data
) {
    public record RateData(
            @JsonProperty("rate") BigDecimal rate,
            @JsonProperty("source") CurrencyDetails source,
            @JsonProperty("destination") CurrencyDetails destination
    ) {}

    public record CurrencyDetails(
            @JsonProperty("currency") String currency,
            @JsonProperty("amount") BigDecimal amount
    ) {}
}