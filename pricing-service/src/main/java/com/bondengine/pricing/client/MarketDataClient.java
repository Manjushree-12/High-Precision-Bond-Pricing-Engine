package com.bondengine.pricing.client;

import com.bondengine.pricing.dto.MarketQuoteResponse;
import tools.jackson.databind.json.JsonMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class MarketDataClient {

    private final HttpClient httpClient;
    private final JsonMapper objectMapper;

    @Value("${market.data.url}")
    private String baseUrl;

    public MarketDataClient(HttpClient httpClient,
                            JsonMapper objectMapper) {
        this.httpClient = httpClient;
        this.objectMapper = objectMapper;
    }

    public MarketQuoteResponse getYield(
            String isin,
            LocalDate valuationDate) throws Exception {

        String encodedIsin = URLEncoder.encode(
                isin, StandardCharsets.UTF_8
        );

        String url = baseUrl
                + "/api/market-data/quotes/historical"
                + "?isin=" + encodedIsin
                + "&quoteType=YIELD"
                + "&valuationDate=" + valuationDate;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch market yield");
        }

        return objectMapper.readValue(
                response.body(),
                MarketQuoteResponse.class
        );
    }
}