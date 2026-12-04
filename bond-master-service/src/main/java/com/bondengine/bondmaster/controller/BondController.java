package com.bondengine.bondmaster.controller;

import com.bondengine.bondmaster.entity.Bond;
import com.bondengine.bondmaster.service.BondService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.bondengine.bondmaster.dto.BondRequest;
import com.bondengine.bondmaster.dto.BondResponse;

@RestController
@RequestMapping("/api/bonds")
public class BondController {

    private final BondService bondService;

    public BondController(BondService bondService) {
        this.bondService = bondService;
    }
 @PostMapping
public BondResponse createBond(@Valid @RequestBody BondRequest request) {
    return bondService.createBond(request);
}
@GetMapping
public List<BondResponse> getAllBonds() {
    return bondService.getAllBonds();
}
@GetMapping("/{id}")
public BondResponse getBondById(@PathVariable Long id) {
    return bondService.getBondById(id);
}
@PutMapping("/{id}")
public BondResponse updateBond(
        @PathVariable Long id,
        @Valid @RequestBody BondRequest request) {

    return bondService.updateBond(id, request);
}
@DeleteMapping("/{id}")
public String deleteBond(@PathVariable Long id) {

    bondService.deleteBond(id);

    return "Bond deleted successfully";
}
}