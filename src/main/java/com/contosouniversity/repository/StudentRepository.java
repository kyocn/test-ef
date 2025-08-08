package com.contosouniversity.repository;

import com.contosouniversity.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByLastNameContainingIgnoreCase(String keyword, Pageable pageable);
}
