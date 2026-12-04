package com.bondengine.bondmaster.repository;

import com.bondengine.bondmaster.entity.Bond;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BondRepository extends JpaRepository<Bond, Long> {
    boolean existsByIsinAndBondIdNot(String isin, Long bondId);
    List<Bond> findByStatusNot(String status);

}