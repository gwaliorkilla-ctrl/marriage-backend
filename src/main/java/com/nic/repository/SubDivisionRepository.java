package com.nic.repository;

import com.nic.model.SubDivision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubDivisionRepository extends JpaRepository<SubDivision, Integer> {
}