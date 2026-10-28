package com.nic.repository;

import com.nic.model.DocumentMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<DocumentMaster, String> {
    // Standard CRUD methods (findById, save, deleteById, findAll) are built-in
}