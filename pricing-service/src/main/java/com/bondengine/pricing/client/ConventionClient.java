
package com.bondengine.pricing.client;

import com.bondengine.pricing.dto.DayCountRequest;
import com.bondengine.pricing.dto.DayCountResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class ConventionClient {

    private final HttpClient httpClient;
    private final JsonMapper objectMapper;

    @Value("${convention.url}")
    private String baseUrl;

    public ConventionClient(
            HttpClient httpClient,
            JsonMapper objectMapper) {
        this.httpClient = httpClient;
        this.objectMapper = objectMapper;
    }

    public DayCountResponse calculateYearFraction(
            DayCountRequest dayCountRequest) throws Exception {

        String requestBody =
                objectMapper.writeValueAsString(dayCountRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        baseUrl + "/api/conventions/day-count/calculate"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "Failed to calculate year fraction: " + response.body());
        }

        return objectMapper.readValue(
                response.body(),
                DayCountResponse.class
        );
    }
}
