package com.nic.repository;

import com.nic.model.StatusAppl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusApplRepository extends JpaRepository<StatusAppl, Integer> {
}