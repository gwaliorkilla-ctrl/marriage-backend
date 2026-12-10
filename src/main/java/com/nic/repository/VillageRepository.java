package com.nic.repository;

import com.nic.model.MVillage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VillageRepository extends JpaRepository<MVillage, Integer> {
    List<MVillage> findByTehsilCode(Integer tehsilCode);
}