package com.nic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "tbllogin", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tbllogin {

    @Id
    @Column(name = "username", length = 50, nullable = false)
    private String username;

    @Column(name = "pass", length = 100, nullable = false)
    private String pass;

    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser", length = 50)
    private String muser;

    @Column(name = "mwindow", length = 50)
    private String mwindow;

    @Column(name = "no_logged")
    private Integer noLogged;
}