package com.nic.service;

import com.nic.model.StatusAppl;
import com.nic.repository.StatusApplRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StatusApplService {

    @Autowired
    private StatusApplRepository repository;

    public List<StatusAppl> getAllStatuses() {
        return repository.findAll();
    }

    public Optional<StatusAppl> getStatusById(Integer statusCode) {
        return repository.findById(statusCode);
    }

    public StatusAppl saveStatus(StatusAppl statusAppl) {
        return repository.save(statusAppl);
    }

    public StatusAppl updateStatus(Integer statusCode, StatusAppl statusDetails) {
        StatusAppl status = repository.findById(statusCode)
                .orElseThrow(() -> new RuntimeException("Status not found with code: " + statusCode));
        
        status.setStatusDescription(statusDetails.getStatusDescription());
        status.setMydesc(statusDetails.getMydesc());
        
        return repository.save(status);
    }

    public void deleteStatus(Integer statusCode) {
        repository.deleteById(statusCode);
    }
}