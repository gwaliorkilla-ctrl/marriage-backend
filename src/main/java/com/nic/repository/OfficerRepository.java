package com.nic.repository;

import com.nic.model.MOfficer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfficerRepository extends JpaRepository<MOfficer, String> {
    List<MOfficer> findByDepartment(String department);
    List<MOfficer> findByCurrentYn(String currentYn);
}