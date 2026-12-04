
package com.bondengine.orchestrator.client;

import com.bondengine.orchestrator.dto.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class DemandClient {

    private final HttpClient httpClient;
    private final JsonMapper jsonMapper;

    @Value("${demand.url}")
    private String baseUrl;

    public DemandClient(HttpClient httpClient, JsonMapper jsonMapper) {
        this.httpClient = httpClient;
        this.jsonMapper = jsonMapper;
    }

    public DemandAnalysisResponse analyze(DemandAnalysisRequest request) {

        try {
            String body = jsonMapper.writeValueAsString(request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/api/demand/analyze"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    httpRequest,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Demand Analytics Service failed: " + response.body());
            }

            return jsonMapper.readValue(
                    response.body(), DemandAnalysisResponse.class);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to communicate with Demand Analytics Service", e);
        }
    }
}
