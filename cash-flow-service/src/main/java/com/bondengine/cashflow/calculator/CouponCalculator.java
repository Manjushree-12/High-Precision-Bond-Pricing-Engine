

package com.bondengine.cashflow.calculator;

import com.bondengine.cashflow.dto.BondResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class CouponCalculator {

    public BigDecimal calculateCoupon(BondResponse bond) {

        if ("ZERO_COUPON".equals(bond.getBondType())) {
            return BigDecimal.ZERO.setScale(6, RoundingMode.HALF_UP);
        }

        int frequency = switch (bond.getCouponFrequency()) {
            case "ANNUAL" -> 1;
            case "SEMI_ANNUAL" -> 2;
            case "QUARTERLY" -> 4;
            default -> throw new IllegalArgumentException(
                    "Unsupported coupon frequency"
            );
        };

        return bond.getFaceValue()
                .multiply(bond.getCouponRate())
                .divide(BigDecimal.valueOf(100L * frequency),
                        6, RoundingMode.HALF_UP);
    }
}
