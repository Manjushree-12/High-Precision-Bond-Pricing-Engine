
package com.bondengine.cashflow.client;

import com.bondengine.cashflow.dto.BondResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BondMasterClient {

    private final RestClient bondMasterRestClient;

    public BondMasterClient(RestClient bondMasterRestClient) {
        this.bondMasterRestClient = bondMasterRestClient;
    }

    public BondResponse getBondById(Long bondId) {

        return bondMasterRestClient.get()
                .uri("/api/bonds/{id}", bondId)
                .retrieve()
                .body(BondResponse.class);
    }
}
