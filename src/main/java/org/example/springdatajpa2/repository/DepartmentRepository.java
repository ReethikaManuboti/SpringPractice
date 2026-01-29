package org.example.springdatajpa2.repository;



import org.example.springdatajpa2.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
