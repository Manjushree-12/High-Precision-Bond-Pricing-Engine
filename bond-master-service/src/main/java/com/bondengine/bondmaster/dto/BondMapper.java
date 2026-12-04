package com.bondengine.bondmaster.dto;

import com.bondengine.bondmaster.entity.Bond;

public class BondMapper {

    // Convert Request DTO into Entity
    public static Bond toEntity(BondRequest request) {

        Bond bond = new Bond();

        bond.setIsin(request.getIsin());
        bond.setIssuerName(request.getIssuerName());
        bond.setFaceValue(request.getFaceValue());
        bond.setCouponRate(request.getCouponRate());
        bond.setCouponFrequency(request.getCouponFrequency());
        bond.setIssueDate(request.getIssueDate());
        bond.setMaturityDate(request.getMaturityDate());
        bond.setCurrency(request.getCurrency());
        bond.setBondType(request.getBondType());
        bond.setStatus(request.getStatus());

        return bond;
    }

    // Convert Entity into Response DTO
    public static BondResponse toResponse(Bond bond) {

        BondResponse response = new BondResponse();

        response.setBondId(bond.getBondId());
        response.setIsin(bond.getIsin());
        response.setIssuerName(bond.getIssuerName());
        response.setFaceValue(bond.getFaceValue());
        response.setCouponRate(bond.getCouponRate());
        response.setCouponFrequency(bond.getCouponFrequency());
        response.setIssueDate(bond.getIssueDate());
        response.setMaturityDate(bond.getMaturityDate());
        response.setCurrency(bond.getCurrency());
        response.setBondType(bond.getBondType());
        response.setStatus(bond.getStatus());

        return response;
    }
}