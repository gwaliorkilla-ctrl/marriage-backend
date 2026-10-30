package com.nic.repository;

import com.nic.model.MarriageApplicant;
import com.nic.model.MarriageApplicantId;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MarriageApplicantRepository extends JpaRepository<MarriageApplicant, MarriageApplicantId> {

    @Query("SELECT m FROM MarriageApplicant m WHERE m.id.compCode = :compCode AND FUNCTION('YEAR', m.id.dateOfApplication) = :year")
    Optional<MarriageApplicant> findByCompCodeAndYear(
        @Param("compCode") Integer compCode, 
        @Param("year") Integer year
    );

    // Delete records matching compCode and year (passed as String converted to Integer)
    @Modifying
    @Transactional
    @Query("DELETE FROM MarriageApplicant m WHERE m.id.compCode = :compCode AND FUNCTION('YEAR', m.id.dateOfApplication) = :year")
    int deleteByCompCodeAndYear(
        @Param("compCode") Integer compCode, 
        @Param("year") Integer year
    );

    @Query("SELECT MAX(m.id.compCode) FROM MarriageApplicant m WHERE FUNCTION('YEAR', m.id.dateOfApplication) = :year")
    Integer findMaxCompCodeByYear(@Param("year") Integer year);

    @Query("SELECT m FROM MarriageApplicant m WHERE m.groom.name LIKE %:name% OR m.bride.name LIKE %:name%")
    List<MarriageApplicant> findByGroomOrBrideName(@Param("name") String name);
}