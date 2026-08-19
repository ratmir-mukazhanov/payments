package com.flowpay.flowpay_api;

import com.flowpay.flowpay_api.client.FlutterwaveClient;
import com.flowpay.flowpay_api.client.SwanClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.util.Map;

@Configuration
public class ApiClientConfig {

    @Bean
    public FlutterwaveClient flutterwaveClient(
            @Value("${flutterwave.api.url}") String baseUrl,
            @Value("${flutterwave.oauth2.url}") String oauthUrl,
            @Value("${flutterwave.oauth2.client-id}") String clientId,
            @Value("${flutterwave.oauth2.client-secret}") String clientSecret) {

        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .requestInterceptor((request, body, execution) -> {

                    // 1. Fetch the temporary Access Token from Flutterwave v4 OAuth server
                    RestClient oauthClient = RestClient.create();
                    MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
                    formData.add("grant_type", "client_credentials");
                    formData.add("client_id", clientId);
                    formData.add("client_secret", clientSecret);

                    Map<String, Object> tokenResponse = oauthClient.post()
                            .uri(oauthUrl)
                            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                            .body(formData)
                            .retrieve()
                            .body(new ParameterizedTypeReference<>() {});

                    String accessToken = (String) tokenResponse.get("access_token");

                    // 2. Inject the token into the headers of the original request
                    request.getHeaders().setBearerAuth(accessToken);

                    // 3. Continue executing the original request
                    return execution.execute(request, body);
                })
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();

        return factory.createClient(FlutterwaveClient.class);
    }

    @Bean
    public SwanClient swanClient(
            @Value("${swan.api.url}") String baseUrl,
            @Value("${swan.oauth2.url}") String oauthUrl,
            @Value("${swan.oauth2.client-id}") String clientId,
            @Value("${swan.oauth2.client-secret}") String clientSecret) {

        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .requestInterceptor((request, body, execution) -> {

                    // 1. Fetch the temporary Access Token from Swan's OAuth server
                    RestClient oauthClient = RestClient.create();
                    MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
                    formData.add("grant_type", "client_credentials");
                    formData.add("client_id", clientId);
                    formData.add("client_secret", clientSecret);

                    Map<String, Object> tokenResponse = oauthClient.post()
                            .uri(oauthUrl + "/oauth2/token")
                            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                            .body(formData)
                            .retrieve()
                            .body(new ParameterizedTypeReference<>() {});

                    String accessToken = (String) tokenResponse.get("access_token");

                    // 2. Inject the token into the headers of the original request
                    request.getHeaders().setBearerAuth(accessToken);

                    // 3. Continue executing the original request
                    return execution.execute(request, body);
                })
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();

        return factory.createClient(SwanClient.class);
    }
}
