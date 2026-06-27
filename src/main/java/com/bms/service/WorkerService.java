package com.bms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bms.entity.User;
import com.bms.entity.Worker;
import com.bms.repository.WorkerRepository;

@Service
public class WorkerService {

    @Autowired
    private WorkerRepository workerRepository;

    public Worker saveWorker(Worker worker) {

        worker.setRole("WORKER");

        return workerRepository.save(worker);
    }
    public List<Worker> getWorkersByOwner(User owner) {

        return workerRepository.findByOwner(owner);
    }

    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }

    public void deleteWorker(Long id) {
        workerRepository.deleteById(id);
    }
    
    public Worker login(String email, String password) {

        Worker worker = workerRepository.findByEmail(email);

        if (worker != null &&
            worker.getPassword().equals(password)) {

            return worker;
        }

        return null;
    }
    public Worker getWorkerByEmail(String email) {

        return workerRepository.findByEmail(email);
    }
    
}