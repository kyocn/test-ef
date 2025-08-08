package com.contosouniversity.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.time.LocalDate;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
public class Student extends Person {

    private LocalDate enrollmentDate;

    @OneToMany(mappedBy = "student")
    private Set<Enrollment> enrollments;

    public String getFullName() {
        return getLastName() + ", " + getFirstMidName();
    }
}
