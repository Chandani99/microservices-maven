package com.rcvgroup.invertory_service.repository;

import com.rcvgroup.invertory_service.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, String> {

    Optional<Inventory> findBySkuCode(String skuCode);
}
