
package com.nic.repository;

import com.nic.model.MarriageOfficer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MarriageOfficerRepository
        extends JpaRepository<MarriageOfficer, String> {

    @Query("""
        SELECT m FROM MarriageOfficer m
        WHERE (:officerName IS NULL OR
               LOWER(m.officerName) LIKE LOWER(CONCAT('%', :officerName, '%')))
          AND (:currentYn IS NULL OR m.currentYn = :currentYn)
          AND (:department IS NULL OR
               LOWER(m.department) = LOWER(:department))
    """)
    Page<MarriageOfficer> searchOfficers(
            @Param("officerName") String officerName,
            @Param("currentYn") String currentYn,
            @Param("department") String department,
            Pageable pageable
    );
}
