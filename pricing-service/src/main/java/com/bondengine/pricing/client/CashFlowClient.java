package com.bondengine.pricing.client;

import com.bondengine.pricing.dto.CashFlowResponse;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.core.type.TypeReference;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Component
public class CashFlowClient {

    private final HttpClient httpClient;
    private final JsonMapper objectMapper;

    @Value("${cash.flow.url}")
    private String baseUrl;

    public CashFlowClient(HttpClient httpClient,
                          JsonMapper objectMapper) {
        this.httpClient = httpClient;
        this.objectMapper = objectMapper;
    }

    public List<CashFlowResponse> getCashFlows(Long bondId)
            throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        baseUrl + "/api/cash-flows/" + bondId
                ))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch cash flows");
        }

        return objectMapper.readValue(
                response.body(),
                new TypeReference<List<CashFlowResponse>>() {}
        );
    }
}