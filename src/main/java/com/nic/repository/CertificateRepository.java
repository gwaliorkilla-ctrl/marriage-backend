package com.nic.repository;

import com.nic.model.CertificateMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<CertificateMaster, String> {
    // Standard CRUD methods (findById, save, deleteById, findAll) are built-in
}