package com.flowpay.flowpay_api.client;

import com.flowpay.flowpay_api.dto.swan.AccountRequest;
import com.flowpay.flowpay_api.dto.swan.AccountResponse;
import com.flowpay.flowpay_api.dto.swan.DebitRequest;
import com.flowpay.flowpay_api.dto.swan.TransactionResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange(url = "/api/v1")
public interface SwanClient {

    // Creates a new sandbox user profile and virtual IBAN
    @PostExchange("/projects/{projectId}/accounts")
    AccountResponse createVirtualIban(
            @PathVariable String projectId,
            @RequestBody AccountRequest request
    );

    // Deducts the Euro amount from the virtual IBAN before routing to Flutterwave
    @PostExchange("/accounts/{accountId}/transactions")
    TransactionResponse debitAccount(
            @PathVariable String accountId,
            @RequestBody DebitRequest request
    );
}
