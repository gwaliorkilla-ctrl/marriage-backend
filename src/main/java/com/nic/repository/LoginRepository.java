package com.nic.repository;

import com.nic.model.Tbllogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<Tbllogin, String> {
}