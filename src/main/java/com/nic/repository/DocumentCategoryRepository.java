package com.nic.repository;

import com.nic.model.DocumentCategory;
import com.nic.model.DocumentCategoryId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentCategoryRepository extends JpaRepository<DocumentCategory, DocumentCategoryId> {

    // Automatically queries WHERE id.certificateCode = ?
    List<DocumentCategory> findByIdCertificateCode(String certificateCode);
}