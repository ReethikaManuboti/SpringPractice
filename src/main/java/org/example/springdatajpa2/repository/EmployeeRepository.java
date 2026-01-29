package org.example.springdatajpa2.repository;

import org.example.springdatajpa2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
