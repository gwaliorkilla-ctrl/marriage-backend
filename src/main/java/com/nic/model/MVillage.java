package com.nic.model;

import jakarta.persistence.*; // Use javax.persistence.* if you are on Spring Boot 2.x
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_village")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MVillage {

    @Id
    @Column(name = "Village_Code", nullable = false)
    private Integer villageCode;

    @Column(name = "State_code")
    private Integer stateCode;

    @Column(name = "District_code")
    private Integer districtCode;

    @Column(name = "Tehsil_code")
    private Integer tehsilCode;

    @Column(name = "Village_Name", length = 40)
    private String villageName;
}