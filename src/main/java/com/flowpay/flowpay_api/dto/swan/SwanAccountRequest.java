package com.flowpay.flowpay_api.dto.swan;

public record SwanAccountRequest(
        String accountHolderName,
        String email,
        String currency
) {}