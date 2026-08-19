package com.flowpay.flowpay_api.client;

import com.flowpay.flowpay_api.dto.flutterwave.RateResponse;
import com.flowpay.flowpay_api.dto.flutterwave.TransferRequest;
import com.flowpay.flowpay_api.dto.flutterwave.TransferResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import java.util.Map;

@HttpExchange(url = "/transfers")
public interface FlutterwaveClient {

    @PostExchange
    TransferResponse executeTransfer(@RequestBody TransferRequest request);

    // Updated to accept a raw Map to guarantee exact JSON structure
    @PostExchange("/rates")
    RateResponse getExchangeRate(@RequestBody Map<String, Object> request);
}
