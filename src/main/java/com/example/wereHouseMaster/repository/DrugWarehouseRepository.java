package com.example.wereHouseMaster.repository;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DrugWarehouseRepository extends JpaRepository<DrugWarehouse, Long> {
    Optional<DrugWarehouse> findByStoreName(String storeName);
}
