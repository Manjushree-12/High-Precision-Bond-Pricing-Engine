
package com.bondengine.cashflow.repository;

import com.bondengine.cashflow.entity.CashFlow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CashFlowRepository extends JpaRepository<CashFlow, Long> {

    List<CashFlow> findByBondIdOrderByPaymentDateAsc(Long bondId);

    void deleteByBondId(Long bondId);
}
