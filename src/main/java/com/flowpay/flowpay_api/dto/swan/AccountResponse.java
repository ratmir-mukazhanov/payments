package com.flowpay.flowpay_api.dto.swan;

public record AccountResponse(
        String id,
        String iban,
        String bic,
        String status,
        String currency
) {}