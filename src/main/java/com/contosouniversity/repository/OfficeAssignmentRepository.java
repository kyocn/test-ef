package com.contosouniversity.repository;

import com.contosouniversity.entity.OfficeAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficeAssignmentRepository extends JpaRepository<OfficeAssignment, Long> {
}
