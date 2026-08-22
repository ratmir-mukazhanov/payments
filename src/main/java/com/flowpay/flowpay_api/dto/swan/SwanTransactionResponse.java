package com.flowpay.flowpay_api.dto.swan;

import java.math.BigDecimal;

public record SwanTransactionResponse(
        String transactionId,
        String status,
        BigDecimal amountDeducted,
        String currency
) {}