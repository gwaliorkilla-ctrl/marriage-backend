package com.nic.repository;

import com.nic.model.MPoliceStation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PoliceStationRepository extends JpaRepository<MPoliceStation, Integer> {
    List<MPoliceStation> findByDistcd(String distcd);
    List<MPoliceStation> findByStatecd(String statecd);
}