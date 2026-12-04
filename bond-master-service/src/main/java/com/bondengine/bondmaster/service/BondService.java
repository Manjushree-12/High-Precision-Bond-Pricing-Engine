package com.bondengine.bondmaster.service;

import com.bondengine.bondmaster.entity.Bond;
import com.bondengine.bondmaster.enums.BondType;
import com.bondengine.bondmaster.repository.BondRepository;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;
import com.bondengine.bondmaster.dto.BondRequest;
import com.bondengine.bondmaster.dto.BondResponse;
import com.bondengine.bondmaster.dto.BondMapper;


@Service
public class BondService {

    private final BondRepository bondRepository;

    public BondService(BondRepository bondRepository) {
        this.bondRepository = bondRepository;
    }
  public BondResponse createBond(BondRequest request) {

    Bond bond = BondMapper.toEntity(request);


    

    validateBondDates(request);
    validateCouponDetails(request);

    Bond savedBond = bondRepository.save(bond);

    return BondMapper.toResponse(savedBond);
}
  public List<BondResponse> getAllBonds() {
List<Bond> bonds = bondRepository.findByStatusNot("INACTIVE");

    return bonds.stream()
            .map(BondMapper::toResponse)
            .toList();
}
public BondResponse getBondById(Long id) {

    Bond bond = bondRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Bond not found with ID: " + id
            ));
            if ("INACTIVE".equals(bond.getStatus())) {

    throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Bond not found with ID: " + id
    );
}

    return BondMapper.toResponse(bond);
}
public BondResponse updateBond(Long id, BondRequest request) {

    Bond existingBond = bondRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Bond not found with ID: " + id
            ));
            validateBondDates(request);
            validateCouponDetails(request);
            if (bondRepository.existsByIsinAndBondIdNot(
        request.getIsin(), id)) {

    throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "Another bond already exists with this ISIN"
    );
}

    existingBond.setIsin(request.getIsin());
    existingBond.setIssuerName(request.getIssuerName());
    existingBond.setFaceValue(request.getFaceValue());
    existingBond.setCouponRate(request.getCouponRate());
    existingBond.setCouponFrequency(request.getCouponFrequency());
    existingBond.setIssueDate(request.getIssueDate());
    existingBond.setMaturityDate(request.getMaturityDate());
    existingBond.setCurrency(request.getCurrency());
    existingBond.setBondType(request.getBondType());
    existingBond.setStatus(request.getStatus());

    Bond updatedBond = bondRepository.save(existingBond);

    return BondMapper.toResponse(updatedBond);
}
public void deleteBond(Long id) {

    Bond existingBond = bondRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Bond not found with ID: " + id
            ));

    existingBond.setStatus("INACTIVE");

    bondRepository.save(existingBond);
}
private void validateBondDates(BondRequest request) {

    if (request.getIssueDate() == null ||
        request.getMaturityDate() == null ||
        !request.getMaturityDate().isAfter(request.getIssueDate())) {

        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Maturity date must be after issue date"
        );
    }
}
private void validateCouponDetails(BondRequest request) {

    if (request.getBondType() == BondType.ZERO_COUPON) {

        if (request.getCouponRate() == null ||
            request.getCouponRate().compareTo(BigDecimal.ZERO) != 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Zero-coupon bonds must have a coupon rate of 0"
            );
        }

        if (request.getCouponFrequency() != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Zero-coupon bonds cannot have a coupon frequency"
            );
        }
    }
    else {

        if (request.getCouponRate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coupon rate is required"
            );
        }

        if (request.getCouponFrequency() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Coupon frequency is required for coupon-bearing bonds"
            );
        }
    }
}

}