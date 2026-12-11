package com.nic.repository;

import com.nic.model.ApplicantArms;
import com.nic.model.ApplicantArmsId;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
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

    @Query("SELECT a FROM ApplicantArms a WHERE " +
           "(:compCode IS NULL OR a.id.compCode = :compCode) AND " +
           "(:year IS NULL OR FUNCTION('YEAR', a.id.dateOfApplication) = :year) AND " +
           "(:applicationDate IS NULL OR a.id.dateOfApplication = :applicationDate) AND " +
           "(:name IS NULL OR LOWER(a.applicantName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:fatherName IS NULL OR LOWER(a.applicantFname) LIKE LOWER(CONCAT('%', :fatherName, '%'))) AND " +
           "(:address IS NULL OR LOWER(a.applicantAddress) LIKE LOWER(CONCAT('%', :address, '%'))) AND " +
           "(:fileNo IS NULL OR LOWER(a.filenoNdalalis) LIKE LOWER(CONCAT('%', :fileNo, '%'))) " +
           "ORDER BY a.id.dateOfApplication DESC, a.id.compCode DESC")
    List<ApplicantArms> filterApplicants(
            @Param("compCode") Integer compCode,
            @Param("year") Integer year,
            @Param("applicationDate") LocalDate applicationDate,
            @Param("name") String name,
            @Param("fatherName") String fatherName,
            @Param("address") String address,
            @Param("fileNo") String fileNo
    );
}