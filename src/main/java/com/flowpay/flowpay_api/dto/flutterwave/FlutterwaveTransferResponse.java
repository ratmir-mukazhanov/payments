package com.flowpay.flowpay_api.dto.flutterwave;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record FlutterwaveTransferResponse(
        @JsonProperty("status") String status,
        @JsonProperty("message") String message,
        @JsonProperty("data") TransferData data
) {
    public record TransferData(
            @JsonProperty("id") Long id,
            @JsonProperty("account_number") String accountNumber,
            @JsonProperty("bank_code") String bankCode,
            @JsonProperty("full_name") String fullName,
            @JsonProperty("currency") String currency,
            @JsonProperty("debit_currency") String debitCurrency,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("fee") BigDecimal fee,
            @JsonProperty("status") String status,
            @JsonProperty("reference") String reference,
            @JsonProperty("narration") String narration,
            @JsonProperty("complete_message") String completeMessage
    ) {}
}