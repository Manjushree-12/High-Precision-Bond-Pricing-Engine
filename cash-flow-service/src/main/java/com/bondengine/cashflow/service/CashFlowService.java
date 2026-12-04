
package com.bondengine.cashflow.service;

import com.bondengine.cashflow.calculator.ScheduleGenerator;
import com.bondengine.cashflow.client.BondMasterClient;
import com.bondengine.cashflow.dto.BondResponse;
import com.bondengine.cashflow.dto.CashFlowResponse;
import com.bondengine.cashflow.entity.CashFlow;
import com.bondengine.cashflow.repository.CashFlowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CashFlowService {

    private final BondMasterClient bondMasterClient;
    private final ScheduleGenerator scheduleGenerator;
    private final CashFlowRepository cashFlowRepository;

    public CashFlowService(
            BondMasterClient bondMasterClient,
            ScheduleGenerator scheduleGenerator,
            CashFlowRepository cashFlowRepository) {

        this.bondMasterClient = bondMasterClient;
        this.scheduleGenerator = scheduleGenerator;
        this.cashFlowRepository = cashFlowRepository;
    }

    @Transactional
    public List<CashFlowResponse> generateSchedule(Long bondId) {

        BondResponse bond = bondMasterClient.getBondById(bondId);

        if (!"ACTIVE".equals(bond.getStatus())) {
            throw new IllegalArgumentException(
                    "Cannot generate cash flows for an inactive bond"
            );
        }

        List<CashFlow> cashFlows =
                scheduleGenerator.generateSchedule(bond);

        cashFlowRepository.deleteByBondId(bondId);

        List<CashFlow> savedCashFlows =
                cashFlowRepository.saveAll(cashFlows);

        return savedCashFlows.stream()
                .map(this::toResponse)
                .toList();
    }

    public List<CashFlowResponse> getCashFlows(Long bondId) {

        return cashFlowRepository
                .findByBondIdOrderByPaymentDateAsc(bondId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private CashFlowResponse toResponse(CashFlow cashFlow) {

        CashFlowResponse response = new CashFlowResponse();

        response.setCashFlowId(cashFlow.getCashFlowId());
        response.setBondId(cashFlow.getBondId());
        response.setIsin(cashFlow.getIsin());
        response.setPaymentDate(cashFlow.getPaymentDate());
        response.setCouponAmount(cashFlow.getCouponAmount());
        response.setPrincipalAmount(cashFlow.getPrincipalAmount());
        response.setTotalAmount(cashFlow.getTotalAmount());
        response.setCashFlowType(cashFlow.getCashFlowType());
        response.setContractualDate(cashFlow.getContractualDate());

        return response;
    }
}
