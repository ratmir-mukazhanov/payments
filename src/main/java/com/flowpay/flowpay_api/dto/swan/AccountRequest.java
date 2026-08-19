package com.flowpay.flowpay_api.dto.swan;

public record AccountRequest(
        String accountHolderName,
        String email,
        String currency
) {}