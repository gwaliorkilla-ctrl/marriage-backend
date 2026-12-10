package com.nic.repository;

import com.nic.model.ApplicantArms;
import com.nic.model.ApplicantArmsId;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicantArmsRepository extends JpaRepository<ApplicantArms, ApplicantArmsId> {

    @Query("SELECT a FROM ApplicantArms a WHERE a.id.compCode = :compCode AND FUNCTION('YEAR', a.id.dateOfApplication) = :year")
    Optional<ApplicantArms> findByCompCodeAndYear(
            @Param("compCode") Integer compCode,
            @Param("year") Integer year
    );

    @Modifying
    @Transactional
    @Query("DELETE FROM ApplicantArms a WHERE a.id.compCode = :compCode AND FUNCTION('YEAR', a.id.dateOfApplication) = :year")
    int deleteByCompCodeAndYear(
            @Param("compCode") Integer compCode,
            @Param("year") Integer year
    );

    @Query("SELECT MAX(a.id.compCode) FROM ApplicantArms a WHERE FUNCTION('YEAR', a.id.dateOfApplication) = :year")
    Integer findMaxCompCodeByYear(@Param("year") Integer year);

    @Query("SELECT a FROM ApplicantArms a WHERE a.applicantName LIKE %:name% OR a.applicantFname LIKE %:name%")
    List<ApplicantArms> findByApplicantOrFatherName(@Param("name") String name);
}