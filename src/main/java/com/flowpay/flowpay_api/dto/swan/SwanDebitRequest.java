package com.flowpay.flowpay_api.dto.swan;

import java.math.BigDecimal;

public record SwanDebitRequest(
        BigDecimal amount,
        String currency,
        String reference
) {}