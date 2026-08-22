package com.flowpay.flowpay_api.service;

import com.flowpay.flowpay_api.client.FlutterwaveClient;
import com.flowpay.flowpay_api.client.SwanClient;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveTransferRequest;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveTransferResponse;
import com.flowpay.flowpay_api.dto.swan.SwanDebitRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RemittanceOrchestratorService {

    private final FlutterwaveClient flutterwaveClient;
    private final SwanClient swanClient;

    @Transactional
    public FlutterwaveTransferResponse sendRemittance(
            String userAccountId,
            BigDecimal eurAmount,
            String destinationBankCode,
            String destinationPhoneOrAccount,
            String destinationCurrency,
            BigDecimal destinationAmount
    ) {
        String referenceId = "REM-" + UUID.randomUUID();

        // 1. Deduct funds from user's Euro virtual account (BaaS)
        swanClient.debitAccount(userAccountId, new SwanDebitRequest(eurAmount, "EUR", referenceId));

        // 2. Initiate payout to African recipient via Flutterwave
        FlutterwaveTransferRequest transferPayload = new FlutterwaveTransferRequest(
                destinationBankCode,
                destinationPhoneOrAccount,
                destinationAmount,
                "Remittance transfer: " + referenceId,
                destinationCurrency,
                referenceId,
                "https://your-domain.com/api/webhooks/flutterwave",
                "EUR"
        );

        return flutterwaveClient.executeTransfer(transferPayload);
    }
}