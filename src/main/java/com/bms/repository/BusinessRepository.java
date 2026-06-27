package com.bms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bms.entity.Business;

public interface BusinessRepository
        extends JpaRepository<Business, Long> {

}