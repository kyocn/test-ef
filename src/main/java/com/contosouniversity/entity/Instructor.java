package com.contosouniversity.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;
import java.time.LocalDate;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
public class Instructor extends Person {

    private LocalDate hireDate;

    @ManyToMany(mappedBy = "instructors")
    private Set<Course> courses;

    @OneToOne(mappedBy = "instructor")
    private OfficeAssignment officeAssignment;
}
