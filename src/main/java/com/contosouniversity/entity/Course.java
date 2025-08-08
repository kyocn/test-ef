package com.contosouniversity.entity;

import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.util.Set;

@Data
@Entity
public class Course {

    @Id
    private Long id;

    @Size(min = 3, max = 50)
    private String title;

    @Range(min = 0, max = 5)
    private int credits;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "course")
    private Set<Enrollment> enrollments;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "course_instructor",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "instructor_id"))
    private Set<Instructor> instructors;
}
