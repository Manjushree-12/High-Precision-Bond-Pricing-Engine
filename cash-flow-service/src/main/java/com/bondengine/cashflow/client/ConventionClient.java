
package com.bondengine.cashflow.client;

import com.bondengine.cashflow.dto.BusinessDayRequest;
import com.bondengine.cashflow.dto.BusinessDayResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ConventionClient {

    private final RestClient restClient;

    public ConventionClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    public BusinessDayResponse adjustDate(BusinessDayRequest request) {

        return restClient.post()
                .uri("/api/conventions/business-days/adjust")
                .body(request)
                .retrieve()
                .body(BusinessDayResponse.class);
    }
}
