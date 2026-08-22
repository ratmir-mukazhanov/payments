package com.flowpay.flowpay_api.client;

import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveRateResponse;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveTransferRequest;
import com.flowpay.flowpay_api.dto.flutterwave.FlutterwaveTransferResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import java.util.Map;

@HttpExchange(url = "/transfers")
public interface FlutterwaveClient {

    @PostExchange
    FlutterwaveTransferResponse executeTransfer(@RequestBody FlutterwaveTransferRequest request);

    // Updated to accept a raw Map to guarantee exact JSON structure
    @PostExchange("/rates")
    FlutterwaveRateResponse getExchangeRate(@RequestBody Map<String, Object> request);
}
