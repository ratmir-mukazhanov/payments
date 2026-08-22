package com.flowpay.flowpay_api.dto.swan;

public record SwanAccountResponse(
        String id,
        String iban,
        String bic,
        String status,
        String currency
) {}