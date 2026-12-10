package com.nic.repository;

import com.nic.model.MTehsil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TehsilRepository extends JpaRepository<MTehsil, Integer> {
    List<MTehsil> findByDistrictCode(Integer districtCode);
    List<MTehsil> findByStateCode(Integer stateCode);
}