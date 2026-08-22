package com.flowpay.flowpay_api.controller;

import com.flowpay.flowpay_api.client.FlutterwaveClient;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveRateResponse;
import com.flowpay.flowpay_api.service.RemittanceOrchestratorService;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveTransferResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/remittances")
@RequiredArgsConstructor
public class RemittanceController {

    private final RemittanceOrchestratorService orchestratorService;
    private final FlutterwaveClient flutterwaveClient;

    @GetMapping("/quote")
    public ResponseEntity<FlutterwaveRateResponse> getTransferQuote(
            @RequestParam("amountEur") BigDecimal amountEur,
            @RequestParam("targetCurrency") String targetCurrency
    ) {

        // 1. Build the source object (with the actual Euro amount)
        Map<String, Object> source = Map.of(
                "currency", "EUR",
                "amount", amountEur
        );

        // 2. Build the destination object (Feed it a '1' to satisfy the strict validator)
        Map<String, Object> destination = Map.of(
                "currency", targetCurrency,
                "amount", BigDecimal.ONE // <--- THE FIX
        );

        // 3. Combine them into the final payload
        Map<String, Object> payload = Map.of(
                "source", source,
                "destination", destination
        );

        FlutterwaveRateResponse quote = flutterwaveClient.getExchangeRate(payload);
        return ResponseEntity.ok(quote);
    }

    public record SendRemittancePayload(
            @NotNull String swanAccountId,
            @NotNull BigDecimal amountEur,
            @NotNull String destinationBankCode,
            @NotNull String destinationAccount,
            @NotNull String destinationCurrency,
            @NotNull BigDecimal destinationAmount
    ) {}

    @PostMapping("/send")
    public ResponseEntity<FlutterwaveTransferResponse> executeTransfer(@Valid @RequestBody SendRemittancePayload payload) {
        FlutterwaveTransferResponse response = orchestratorService.sendRemittance(
                payload.swanAccountId(),
                payload.amountEur(),
                payload.destinationBankCode(),
                payload.destinationAccount(),
                payload.destinationCurrency(),
                payload.destinationAmount()
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/webhooks/flutterwave")
    public ResponseEntity<Void> handleFlutterwaveWebhook(
            @RequestHeader(value = "verif-hash", required = false) String signature,
            @RequestBody Map<String, Object> webhookPayload
    ) {
        // Asynchronously update internal transaction state to COMPLETED or FAILED
        return ResponseEntity.ok().build();
    }
}