package com.bondengine.pricing.client;

import com.bondengine.pricing.dto.BondResponse;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class BondMasterClient {

    private final HttpClient httpClient;


    @Value("${bond.master.url}")
    private String baseUrl;

  private final JsonMapper objectMapper;

public BondMasterClient(HttpClient httpClient, JsonMapper objectMapper) {
    this.httpClient = httpClient;
    this.objectMapper = objectMapper;
}

    public BondResponse getBond(Long bondId) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/bonds/" + bondId))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch bond details");
        }

        return objectMapper.readValue(
                response.body(),
                BondResponse.class
        );
    }
}