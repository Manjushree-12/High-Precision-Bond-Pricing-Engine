
package com.bondengine.orchestrator.client;

import com.bondengine.orchestrator.dto.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
@Component
public class PricingClient {

    private final HttpClient httpClient;
    private final JsonMapper jsonMapper;

    @Value("${pricing.url}")
    private String baseUrl;

    public PricingClient(HttpClient httpClient, JsonMapper jsonMapper) {
        this.httpClient = httpClient;
        this.jsonMapper = jsonMapper;
    }

    public PricingResponse calculate(PricingRequest request) {

        try {
            String url = baseUrl + "/api/pricing/calculate/"
                    + request.getBondId()
                    + "?valuationDate=" + request.getValuationDate()
                    + "&settlementDate=" + request.getSettlementDate()
                    + "&dayCountConvention=" + request.getDayCountConvention();

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    httpRequest,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Pricing Service failed: " + response.body());
            }

            return jsonMapper.readValue(
                    response.body(), PricingResponse.class);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to communicate with Pricing Service", e);
        }
    }
}
