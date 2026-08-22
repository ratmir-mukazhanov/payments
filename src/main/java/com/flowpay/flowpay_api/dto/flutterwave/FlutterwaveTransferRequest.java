package com.flowpay.flowpay_api.dto.flutterwave;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record FlutterwaveTransferRequest(
        @JsonProperty("account_bank") @NotBlank String accountBank,
        @JsonProperty("account_number") @NotBlank String accountNumber,
        @JsonProperty("amount") @NotNull @Positive BigDecimal amount,
        @JsonProperty("narration") String narration,
        @JsonProperty("currency") @NotBlank String currency, // e.g., "XOF", "GHS", "NGN"
        @JsonProperty("reference") @NotBlank String reference,
        @JsonProperty("callback_url") String callbackUrl,
        @JsonProperty("debit_currency") String debitCurrency // e.g., "EUR"
) {}