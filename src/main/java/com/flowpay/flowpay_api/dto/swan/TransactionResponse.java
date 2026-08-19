package com.flowpay.flowpay_api.dto.swan;

import java.math.BigDecimal;

public record TransactionResponse(
        String transactionId,
        String status,
        BigDecimal amountDeducted,
        String currency
) {}