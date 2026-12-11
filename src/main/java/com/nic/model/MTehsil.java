package com.nic.model;

import jakarta.persistence.*; // Use javax.persistence.* if you are on Spring Boot 2.x
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_tehsil")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MTehsil {

    @Id
    @Column(name = "tehsil_code", nullable = false)
    private Integer tehsilCode;

    @Column(name = "state_code")
    private Integer stateCode;

    @Column(name = "district_code", nullable = false)
    private Integer districtCode;

    @Column(name = "tehsil_Name", length = 30)
    private String tehsilName;

    @Column(name = "tehsil_HQName", length = 50)
    private String tehsilHqName;

    @Column(name = "noofvillages")
    private Integer noofvillages;

    @Column(name = "noofpanchayats")
    private Integer noofpanchayats;
}