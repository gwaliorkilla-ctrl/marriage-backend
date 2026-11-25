package com.nic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "vw_subdivision_name_unicode", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubDivision {

    @Id
    @Column(name = "subdivision_cd", length = 50, nullable = false)
    private Integer subdivisionCd;

    @Column(name = "subdivision_name", length = 150)
    private String subdivisionName;
}