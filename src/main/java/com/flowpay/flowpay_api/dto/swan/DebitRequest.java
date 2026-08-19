package com.flowpay.flowpay_api.dto.swan;

import java.math.BigDecimal;

public record DebitRequest(
        BigDecimal amount,
        String currency,
        String reference
) {}