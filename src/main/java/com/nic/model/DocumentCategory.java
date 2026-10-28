package com.nic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "m_document_category", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentCategory {

    @EmbeddedId
    private DocumentCategoryId id;

    @Column(name = "Document_Category_code")
    private String documentCategoryCode;

    @Column(name = "Document_Category_Desc")
    private String documentCategoryDesc;

    @Column(name = "priority")
    private Integer priority;

    @Column(name = "print_point_no")
    private String printPointNo;

    // Audit and Metadata
    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser")
    private String muser;
}