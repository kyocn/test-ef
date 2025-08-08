package com.contosouniversity.entity;

import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Data
@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 50)
    private String name;

    private BigDecimal budget;

    private LocalDate startDate;

    @Version
    private Integer version;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor administrator;

    @OneToMany(mappedBy = "department")
    private Set<Course> courses;
}
