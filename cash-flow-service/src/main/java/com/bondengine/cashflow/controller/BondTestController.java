
package com.bondengine.cashflow.controller;

import com.bondengine.cashflow.client.BondMasterClient;
import com.bondengine.cashflow.dto.BondResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test/bonds")
public class BondTestController {

    private final BondMasterClient bondMasterClient;

    public BondTestController(BondMasterClient bondMasterClient) {
        this.bondMasterClient = bondMasterClient;
    }

    @GetMapping("/{id}")
    public BondResponse getBond(@PathVariable Long id) {
        return bondMasterClient.getBondById(id);
    }
}
