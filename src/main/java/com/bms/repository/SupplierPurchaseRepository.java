package com.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bms.entity.Supplier;
import com.bms.entity.SupplierPurchase;
import com.bms.entity.User;

public interface SupplierPurchaseRepository
        extends JpaRepository<SupplierPurchase, Long>{

    List<SupplierPurchase> findByOwner(User owner);

    List<SupplierPurchase> findBySupplier(Supplier supplier);

    List<SupplierPurchase> findBySupplierAndOwner(
            Supplier supplier,
            User owner);

}