package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PriestInfo {

    @Column(name = "preist_name") private String name;
    @Column(name = "preist_fname") private String fname;
    @Column(name = "preist_age") private Integer age;
    @Column(name = "preist_pres_addr") private String presAddr;
    @Column(name = "preist_prmt_addr") private String prmtAddr;
}