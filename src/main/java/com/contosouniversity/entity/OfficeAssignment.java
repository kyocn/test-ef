package com.contosouniversity.entity;

import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.Size;

@Data
@Entity
public class OfficeAssignment {

    @Id
    private Long id;

    @Size(max = 50)
    private String location;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Instructor instructor;
}
