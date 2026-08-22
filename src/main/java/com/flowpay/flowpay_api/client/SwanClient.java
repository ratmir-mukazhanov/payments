package com.flowpay.flowpay_api.client;

import com.flowpay.flowpay_api.dto.swan.SwanAccountRequest;
import com.flowpay.flowpay_api.dto.swan.SwanAccountResponse;
import com.flowpay.flowpay_api.dto.swan.SwanDebitRequest;
import com.flowpay.flowpay_api.dto.swan.SwanTransactionResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange(url = "/api/v1")
public interface SwanClient {

    // Creates a new sandbox user profile and virtual IBAN
    @PostExchange("/projects/{projectId}/accounts")
    SwanAccountResponse createVirtualIban(
            @PathVariable String projectId,
            @RequestBody SwanAccountRequest request
    );

    // Deducts the Euro amount from the virtual IBAN before routing to Flutterwave
    @PostExchange("/accounts/{accountId}/transactions")
    SwanTransactionResponse debitAccount(
            @PathVariable String accountId,
            @RequestBody SwanDebitRequest request
    );
}
