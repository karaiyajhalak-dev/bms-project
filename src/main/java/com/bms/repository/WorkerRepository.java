package com.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bms.entity.User;
import com.bms.entity.Worker;

@Repository
public interface WorkerRepository
        extends JpaRepository<Worker, Long> {

    Worker findByEmail(String email);
    List<Worker> findByOwner(User owner);
}